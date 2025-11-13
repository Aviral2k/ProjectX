cmake_minimum_required(VERSION 3.22.1)
project(edgeproc)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

add_library(edgeproc SHARED
    native-lib.cpp
)

find_library(log-lib log)

option(NO_OPENCV "Build without OpenCV (pass-through processing)" OFF)

if (DEFINED ENV{OPENCV_ANDROID_SDK} AND NOT NO_OPENCV)
    set(OpenCV_DIR "$ENV{OPENCV_ANDROID_SDK}/sdk/native/jni")
    message(STATUS "OpenCV_DIR=$ENV{OPENCV_ANDROID_SDK}/sdk/native/jni")
    find_package(OpenCV REQUIRED)
    if (OpenCV_FOUND)
        message(STATUS "Found OpenCV: ${OpenCV_VERSION}")
        target_include_directories(edgeproc PRIVATE ${OpenCV_INCLUDE_DIRS})
        target_link_libraries(edgeproc ${OpenCV_LIBS})
        target_compile_definitions(edgeproc PRIVATE WITH_OPENCV=1)
    else()
        message(WARNING "OpenCV not found, building without OpenCV")
        target_compile_definitions(edgeproc PRIVATE NO_OPENCV=1)
    endif()
else()
    message(WARNING "OPENCV_ANDROID_SDK not set or NO_OPENCV enabled, building without OpenCV")
    target_compile_definitions(edgeproc PRIVATE NO_OPENCV=1)
endif()

target_link_libraries(edgeproc
    ${log-lib}
    android
)


