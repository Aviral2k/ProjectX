#include <jni.h>
#include <vector>
#include <android/log.h>

#ifdef WITH_OPENCV
#include <opencv2/imgproc.hpp>
#include <opencv2/core.hpp>
#endif

#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, "edgeproc", __VA_ARGS__)
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, "edgeproc", __VA_ARGS__)

static void rgbaToGray(const unsigned char* rgba, int width, int height, std::vector<unsigned char>& outRgba) {
    outRgba.resize(static_cast<size_t>(width) * height * 4);
    const size_t n = static_cast<size_t>(width) * height;
    for (size_t i = 0; i < n; ++i) {
        int r = rgba[i * 4 + 0];
        int g = rgba[i * 4 + 1];
        int b = rgba[i * 4 + 2];
        unsigned char gray = static_cast<unsigned char>(0.299 * r + 0.587 * g + 0.114 * b);
        outRgba[i * 4 + 0] = gray;
        outRgba[i * 4 + 1] = gray;
        outRgba[i * 4 + 2] = gray;
        outRgba[i * 4 + 3] = 255;
    }
}

extern "C"
JNIEXPORT jbyteArray JNICALL
Java_com_example_edgeviewer_jni_NativeBridge_nativeProcessFrame(
        JNIEnv* env, jobject /*thiz*/,
        jbyteArray inputRgba, jint width, jint height, jint mode) {
    const int w = width;
    const int h = height;
    if (w <= 0 || h <= 0) {
        return env->NewByteArray(0);
    }
    const int len = w * h * 4;
    jbyte* inBytes = env->GetByteArrayElements(inputRgba, nullptr);
    const unsigned char* rgba = reinterpret_cast<const unsigned char*>(inBytes);

    std::vector<unsigned char> outRgba;

#ifdef WITH_OPENCV
    try {
        cv::Mat src(h, w, CV_8UC4, const_cast<unsigned char*>(rgba));
        cv::Mat dst;
        if (mode == 1) {
            // Canny on grayscale for edge detection, then convert to RGBA
            cv::Mat gray, edges;
            cv::cvtColor(src, gray, cv::COLOR_RGBA2GRAY);
            cv::GaussianBlur(gray, gray, cv::Size(3,3), 0);
            cv::Canny(gray, edges, 80, 160);
            cv::Mat rgbaOut;
            cv::cvtColor(edges, rgbaOut, cv::COLOR_GRAY2RGBA);
            outRgba.assign(rgbaOut.data, rgbaOut.data + rgbaOut.total() * rgbaOut.elemSize());
        } else {
            // Grayscale
            cv::Mat gray, rgbaOut;
            cv::cvtColor(src, gray, cv::COLOR_RGBA2GRAY);
            cv::cvtColor(gray, rgbaOut, cv::COLOR_GRAY2RGBA);
            outRgba.assign(rgbaOut.data, rgbaOut.data + rgbaOut.total() * rgbaOut.elemSize());
        }
    } catch (const std::exception& e) {
        LOGE("OpenCV exception: %s", e.what());
        rgbaToGray(rgba, w, h, outRgba);
    }
#else
    // No OpenCV: do grayscale fallback
    rgbaToGray(rgba, w, h, outRgba);
#endif

    env->ReleaseByteArrayElements(inputRgba, inBytes, JNI_ABORT);

    jbyteArray out = env->NewByteArray(len);
    // If for any reason outRgba is shorter, pad; otherwise copy min(len, size)
    jsize copyLen = static_cast<jsize>(std::min(static_cast<size_t>(len), outRgba.size()));
    env->SetByteArrayRegion(out, 0, copyLen, reinterpret_cast<const jbyte*>(outRgba.data()));
    if (copyLen < len) {
        std::vector<jbyte> pad(len - copyLen, static_cast<jbyte>(0xFF));
        env->SetByteArrayRegion(out, copyLen, len - copyLen, pad.data());
    }
    return out;
}


