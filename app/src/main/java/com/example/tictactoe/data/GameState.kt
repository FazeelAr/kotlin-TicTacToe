package com.example.tictactoe.data

import android.os.Parcel
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

// Add @Parcelize to any data classes you want to save
@Parcelize
data class Cell(val row: Int, val col: Int) : Parcelable

@Parcelize
data class GameState(
    val board: List<List<Player>> = List(3) { List(3) { Player.None } },
    val currentPlayer: Player = Player.X,
    val victoryState: VictoryState = VictoryState.Ongoing
) : Parcelable

// Enums are automatically Parcelable, no change needed here.
enum class Player : Parcelable {
    X {
        override fun writeToParcel(p0: Parcel, p1: Int) {
            TODO("Not yet implemented")
        }

        override fun describeContents(): Int {
            TODO("Not yet implemented")
        }
    }, O {
        override fun writeToParcel(p0: Parcel, p1: Int) {
            TODO("Not yet implemented")
        }

        override fun describeContents(): Int {
            TODO("Not yet implemented")
        }
    }, None {
        override fun writeToParcel(p0: Parcel, p1: Int) {
            TODO("Not yet implemented")
        }

        override fun describeContents(): Int {
            TODO("Not yet implemented")
        }
    }
}

enum class VictoryState : Parcelable {
    PlayerXWins {
        override fun writeToParcel(p0: Parcel, p1: Int) {
            TODO("Not yet implemented")
        }

        override fun describeContents(): Int {
            TODO("Not yet implemented")
        }
    },
    PlayerOWins {
        override fun writeToParcel(p0: Parcel, p1: Int) {
            TODO("Not yet implemented")
        }

        override fun describeContents(): Int {
            TODO("Not yet implemented")
        }
    },
    Draw {
        override fun writeToParcel(p0: Parcel, p1: Int) {
            TODO("Not yet implemented")
        }

        override fun describeContents(): Int {
            TODO("Not yet implemented")
        }
    },
    Ongoing {
        override fun writeToParcel(p0: Parcel, p1: Int) {
            TODO("Not yet implemented")
        }

        override fun describeContents(): Int {
            TODO("Not yet implemented")
        }
    }
}
