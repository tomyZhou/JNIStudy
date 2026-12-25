#include <jni.h>
#include <string>

extern "C" JNIEXPORT jstring

JNICALL
Java_com_example_test_NativeLib_stringFromJNI(
        JNIEnv *env,
        jobject /* this */) {

    std::string hello = "Hello from C++";
    return env->NewStringUTF(hello.c_str());

}




extern "C"
JNIEXPORT jstring JNICALL
Java_com_example_test_NativeLib_uppperString(JNIEnv *env, jobject thiz) {

}