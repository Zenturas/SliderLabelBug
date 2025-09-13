enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
	repositories {
		maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
		gradlePluginPortal()
		mavenCentral()
		mavenLocal()
		google()
	}
}

dependencyResolutionManagement {
	@Suppress("UnstableApiUsage")
	repositories {
		maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
		gradlePluginPortal()
		mavenCentral()
		mavenLocal()
		google()
	}
}

rootProject.name = "SliderLabelBug"
include("bug")
