// Top-level build file where you can add configuration options common to all sub-projects/modules.

//这段代码是 Android 项目根目录的 build.gradle.kts 里声明插件用的，作用是把插件版本统一声明好，但不在根项目里立即应用‌。
// 这样各个子模块（比如 app）可以按需真正启用这些插件，避免版本冲突和重复配置
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.android.library) apply false
}