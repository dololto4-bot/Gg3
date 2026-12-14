package com.stroexd.hsdecktracker.overlay

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ArenaDeckCardItem(
    val cardId: String,
    val name: String,
    val cost: Int,
    val remainingCount: Int,
    val isLegendary: Boolean = false
)

@Composable
fun ArenaDeckLeftPanel(
    cards: List<ArenaDeckCardItem>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .width(196.dp)
            .background(Color(0xCC12151C), RoundedCornerShape(6.dp))
            .padding(4.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        items(cards, key = { it.cardId }) { card ->
            val isDepleted = card.remainingCount <= 0

            // 다 썼을 때(0장) 흑백 + 어둡고 반투명하게 처리
            val rowBg = if (isDepleted) Color(0xFF202227) else Color(0xFF2A313F)
            val costBg = if (isDepleted) Color(0xFF454952) else Color(0xFF1D63B8)
            val nameColor = if (isDepleted) Color(0xFF9EA3AE) else Color.White
            val rowAlpha = if (isDepleted) 0.42f else 1.0f

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(26.dp)
                    .alpha(rowAlpha)
                    .background(rowBg, RoundedCornerShape(4.dp))
                    .border(0.5.dp, Color(0x44FFFFFF), RoundedCornerShape(4.dp)),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(24.dp)
                        .fillMaxHeight()
                        .background(costBg),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = card.cost.toString(),
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = card.name,
                    color = nameColor,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 6.dp)
                )

                if (!isDepleted && (card.remainingCount > 1 || card.isLegendary)) {
                    Box(
                        modifier = Modifier
                            .width(22.dp)
                            .fillMaxHeight()
                            .background(Color(0xFF171A21)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (card.isLegendary) "★" else card.remainingCount.toString(),
                            color = Color(0xFFFFD15C),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }
}
