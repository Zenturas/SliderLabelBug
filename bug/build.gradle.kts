plugins {
	alias(libs.plugins.jetbrainsComposeMultiplatform)
	alias(libs.plugins.jetbrainsComposeCompiler)
	alias(libs.plugins.kotlinMultiplatform)
}

kotlin {
	version = "0"
	group = "com.tests"

	jvm("windows")

	sourceSets {
		val commonMain by getting {
			dependencies {
				implementation(libs.jetbrainsComposeMaterial3)
			}
		}
		val windowsMain by getting {
			dependencies {
				api(compose.desktop.windows_x64)
			}
		}
	}
}
