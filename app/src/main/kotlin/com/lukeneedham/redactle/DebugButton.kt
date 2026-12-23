package com.lukeneedham.redactle

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * The debug button of this app (debug builds only: the library draws it only then), as `WebViewScreen(debugButton = ...)`. The library
 * decides only what a click does, [onClick]; everything else is this app's.
 *
 * It sits in the page's header, in the gap just left of the skull counter, and is sized to the header's controls. The offsets are tuned to
 * the owner's phone, against redactle.net's header (title and puzzle picker on the left, the skull counter and menu on the right): they
 * move if the site's header does.
 */
@Composable
fun BoxScope.RedactleDebugButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .align(Alignment.TopEnd)
            .padding(end = 104.dp, top = 7.dp)
            .size(width = 36.dp, height = 28.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(Color.White.copy(alpha = 0.12f))
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        BasicText("⚙", style = TextStyle(color = Color.White.copy(alpha = 0.8f), fontSize = 16.sp))
    }
}
