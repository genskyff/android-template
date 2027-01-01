package com.example.template.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import com.example.template.R

@Composable
internal fun AppMark(size: Dp) {
    Image(
        painter = painterResource(R.drawable.ic_mark),
        contentDescription = null,
        modifier =
            Modifier.size(size)
                .background(
                    colorResource(R.color.launcher_background),
                    RoundedCornerShape(28),
                ),
    )
}
