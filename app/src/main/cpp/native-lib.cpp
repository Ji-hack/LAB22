#include <jni.h>
#include <string>
#include <algorithm>
#include <climits>
#include <android/log.h>

#define APP_TAG "JNI_SAMPLE"

#define LOG_INFO(...) __android_log_print(
ANDROID_LOG_INFO,
APP_TAG,
__VA_ARGS__
)

#define LOG_ERROR(...) __android_log_print(
ANDROID_LOG_ERROR,
APP_TAG,
__VA_ARGS__
)

extern "C"
JNIEXPORT jstring JNICALL
Java_projet_ensa_ma_app_lab22_1devel_MainActivity_fetchNativeMessage(
        JNIEnv *env,
        jobject){

    return env->NewStringUTF(
            "Hello from native C++ using JNI"
    );
}


extern "C"
JNIEXPORT jint JNICALL
Java_projet_ensa_ma_app_lab22_1devel_MainActivity_computeFactorial(
        JNIEnv *env,
        jobject,
        jint value){

    if(value < 0)
        return -1;

    long long output = 1;

    for(int i=1;i<=value;i++){
        output*=i;

        if(output > INT_MAX){
            return -2;
        }
    }

    return (jint)output;
}



extern "C"
JNIEXPORT jstring JNICALL
Java_projet_ensa_ma_app_lab22_1devel_MainActivity_invertText(
        JNIEnv *env,
        jobject,
        jstring input){

    if(input==nullptr){
        return env->NewStringUTF("");
    }

    const char* rawChars =
            env->GetStringUTFChars(
                    input,
                    nullptr
            );

    std::string text(rawChars);

    env->ReleaseStringUTFChars(
            input,
            rawChars
    );

    std::reverse(
            text.begin(),
            text.end()
    );

    return env->NewStringUTF(
            text.c_str()
    );
}



extern "C"
JNIEXPORT jint JNICALL
Java_projet_ensa_ma_app_lab22_1devel_MainActivity_calculateArraySum(
        JNIEnv *env,
        jobject,
        jintArray values){

    if(values==nullptr)
        return 0;

    jsize size=
            env->GetArrayLength(values);

    jint* elements=
            env->GetIntArrayElements(
                    values,
                    nullptr
            );

    long long total=0;

    for(int i=0;i<size;i++){
        total+=elements[i];
    }

    env->ReleaseIntArrayElements(
            values,
            elements,
            0
    );

    if(total > INT_MAX){
        return -3;
    }

    return (jint)total;
}



extern "C"
JNIEXPORT jlong JNICALL
Java_projet_ensa_ma_app_lab22_1devel_MainActivity_performNativeLoopSum(
        JNIEnv *env,
        jobject,
        jint limit){

    long long total=0;

    for(int i=0;i<limit;i++){
        total+=i;
    }

    return total;
}