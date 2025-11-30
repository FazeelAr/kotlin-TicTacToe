package com.example.tictactoe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
// vvv IMPORT THESE vvv
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
// ^^^ IMPORT THESE ^^^
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tictactoe.components.GameBoard
import com.example.tictactoe.data.Cell
import com.example.tictactoe.data.GameState
import com.example.tictactoe.data.Player
import com.example.tictactoe.data.VictoryState
import com.example.tictactoe.ui.theme.TicTacToeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TicTacToeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GameScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun GameScreen(modifier: Modifier = Modifier) {
    var gameState by rememberSaveable { mutableStateOf(GameState()) }

    fun handleMove(cell: Cell) {
        if (gameState.victoryState != VictoryState.Ongoing || gameState.board[cell.row][cell.col] != Player.None) {
            return
        }
        val newBoard = gameState.board.map { it.toMutableList() }.toMutableList()
        newBoard[cell.row][cell.col] = gameState.currentPlayer
        val newPlayer = if (gameState.currentPlayer == Player.X) Player.O else Player.X
        val newVictoryState = checkWinner(newBoard)
        gameState = GameState(
            board = newBoard,
            currentPlayer = newPlayer,
            victoryState = newVictoryState
        )
    }

    fun resetGame() {
        gameState = GameState()
    }

    // 1. Create and remember a scroll state
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            // 2. Apply the verticalScroll modifier
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Game Title
        Text(
            text = "Tic Tac Toe",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Display whose turn it is or the result of the game
        Text(
            text = getStatusMessage(gameState.victoryState, gameState.currentPlayer),
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // The main game board
        GameBoard(
            gameState = gameState.board,
            onCellClick = { cell -> handleMove(cell) }
        )

        // Show the "Play Again" button only when the game is over
        if (gameState.victoryState != VictoryState.Ongoing) {
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = { resetGame() }) {
                Text("Play Again")
            }
        }
    }
}

// ... (rest of the file remains the same) ...

private fun getStatusMessage(victoryState: VictoryState, currentPlayer: Player): String {
    return when (victoryState) {
        VictoryState.PlayerXWins -> "Player X Wins!"
        VictoryState.PlayerOWins -> "Player O Wins!"
        VictoryState.Draw -> "It's a Draw!"
        VictoryState.Ongoing -> "Player ${currentPlayer}'s Turn"
    }
}

private fun checkWinner(board: List<List<Player>>): VictoryState {
    // Check rows
    for (i in 0..2) {
        if (board[i][0] != Player.None && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
            return if (board[i][0] == Player.X) VictoryState.PlayerXWins else VictoryState.PlayerOWins
        }
    }
    // Check columns
    for (j in 0..2) {
        if (board[0][j] != Player.None && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
            return if (board[0][j] == Player.X) VictoryState.PlayerXWins else VictoryState.PlayerOWins
        }
    }
    // Check diagonals
    if (board[0][0] != Player.None && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
        return if (board[0][0] == Player.X) VictoryState.PlayerXWins else VictoryState.PlayerOWins
    }
    if (board[0][2] != Player.None && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
        return if (board[0][2] == Player.X) VictoryState.PlayerXWins else VictoryState.PlayerOWins
    }
    // Check for draw (if no None cells are left)
    if (board.none { row -> row.any { it == Player.None } }) {
        return VictoryState.Draw
    }
    // Otherwise, the game is ongoing
    return VictoryState.Ongoing
}

@Preview(showBackground = true)
@Composable
fun GameScreenPreview() {
    TicTacToeTheme {
        GameScreen()
    }
}
