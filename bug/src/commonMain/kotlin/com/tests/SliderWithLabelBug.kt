package com.tests

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidthIn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Label
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// https://youtrack.jetbrains.com/issue/CMP-8708/Slider-label-only-appears-after-dragging-stops-when-initiated-from-the-thumb

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SliderWithLabelBug() {
	val interactionState = remember { MutableInteractionSource() }
	var sliderState by remember { mutableFloatStateOf(0f) }

	Column(
		Modifier.padding(
			vertical = 40.dp,
			horizontal = 20.dp
		)
	) {
		Slider(
			interactionSource = interactionState,
			onValueChange = { sliderState = it },
			valueRange = 0f..100f,
			value = sliderState,
			thumb = {
				Label(
					interactionSource = interactionState,
					content = {
						SliderDefaults.Thumb(
							interactionSource = interactionState,
							sliderState = it
						)
					},
					label = {
						PlainTooltip(shape = ShapeDefaults.ExtraLarge) {
							Text(
								textAlign = TextAlign.Center,
								modifier = Modifier.requiredWidthIn(24.dp),
								text = it.value.toString()
							)
						}
					}
				)
			},
			track = {
				SliderDefaults.Track(
					trackCornerSize = Dp.Unspecified,
					sliderState = it,
					colors = SliderDefaults.colors(inactiveTrackColor = MaterialTheme.colorScheme.inversePrimary)
				)
			}
		)
	}
}
