plugins {
    alias(libs.plugins.android.application)
    //AGP 9.0 及以上版本默认启用了内置 Kotlin 支持，不再需要单独应用 kotlin-android 插件来编译 Kotlin 源码。
}

/**
 *
 * 三者关系速查
 * 参数	          管什么	            影响手机运行吗	      和另外两个的关系
 * compileSdk	  编译时可见的 API	不直接影响	      可以高于 targetSdk
 * minSdk	      最低可安装的系统版本	决定哪些设备能装	  必须 ≤ compileSdk
 * targetSdk	  运行时行为规则	    直接影响	          可以低于或等于   compileSdk
 *
 * compileSdk 主要影响编译阶段：它决定了你的代码在编译时能调用哪些 Android API，但不直接改变应用在手机上的运行时行为。
 *
 */
android {
    namespace = "com.example.jnistudy"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.jnistudy"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    implementation(project(":ttob"))


}