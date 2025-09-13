package com.tests

import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.expressiveLightColorScheme
import androidx.compose.ui.window.singleWindowApplication

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
fun main() {
	singleWindowApplication {
		MaterialExpressiveTheme(colorScheme = expressiveLightColorScheme()) {
			SliderWithLabelBug()
		}
	}
}
