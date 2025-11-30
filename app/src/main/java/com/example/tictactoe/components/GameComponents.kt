package com.example.tictactoe.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tictactoe.data.Cell
import com.example.tictactoe.data.Player
import com.example.tictactoe.ui.theme.TicTacToeTheme


@Composable
fun GameBoard(
    modifier: Modifier = Modifier,
    gameState: List<List<Player>>,
    onCellClick: (Cell) -> Unit
) {
    Column(modifier = modifier.size(300.dp)) {
        for (i in 0..2) {
            Row(modifier = Modifier.weight(1f)) {
                for (j in 0..2) {
                    GameCell(
                        player = gameState[i][j],
                        onClick = { onCellClick(Cell(i, j)) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}


@Composable
fun GameCell(player: Player, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val interactionSource = remember { MutableInteractionSource() }
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .padding(4.dp)
            .border(2.dp, Color.Gray)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        if (player != Player.None) {
            Canvas(modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)) {
                when (player) {
                    Player.X -> {
                        // Draw X: two diagonal lines
                        drawLine(
                            color = Color.Red,
                            strokeWidth = 10f,
                            cap = StrokeCap.Round,
                            start = Offset(x = 0f, y = 0f),
                            end = Offset(x = size.width, y = size.height)
                        )
                        drawLine(
                            color = Color.Red,
                            strokeWidth = 10f,
                            cap = StrokeCap.Round,
                            start = Offset(x = size.width, y = 0f),
                            end = Offset(x = 0f, y = size.height)
                        )
                    }
                    Player.O -> {
                        drawCircle(
                            color = Color.Blue,
                            style = Stroke(width = 10f),
                            radius = size.minDimension / 2
                        )
                    }
                    else -> {}
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GameBoardPreview() {
    TicTacToeTheme {
        val previewState = listOf(
            listOf(Player.X, Player.None, Player.O),
            listOf(Player.O, Player.X, Player.None),
            listOf(Player.None, Player.O, Player.X)
        )
        GameBoard(gameState = previewState, onCellClick = {})
    }
}