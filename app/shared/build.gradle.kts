plugins {
    alias(libs.plugins.convention.module.ui)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.designsystem)
            implementation(projects.core.platform.presentation)
        }
    }
}
