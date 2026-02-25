package com.example.tetris

import android.os.Bundle
import android.view.KeyEvent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.tetris.ui.theme.TetrisGreen
import kotlinx.coroutines.delay

import kotlin.math.PI

class MainActivity : ComponentActivity() {
    lateinit var game : Game
    var testR = 0;
    var testP : Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        var spaceHeight = 20
        var spaceWidth = 10

        game = Game(spaceHeight,spaceWidth);

        //draw2D = Draw2D(this, game, spaceHeight, spaceWidth)
        setContent {
            var update by remember {
                mutableStateOf(false)
            }


            Column(modifier = Modifier.fillMaxSize().background(TetrisGreen), horizontalAlignment = Alignment.CenterHorizontally) {
                Renderer(
                    Modifier
                        .fillMaxHeight(0.85f)
                        .fillMaxWidth(), drawable = game, spaceHeight = spaceHeight, spaceWidth = spaceWidth)
                LaunchedEffect(Unit){
                    while (true){
                        withFrameNanos {
                            game.update()
                        }
                        update=!update
                        delay(300)
                    }
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                    Renderer(modifier= Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(0.2f),
                        drawable = game.NextFigure,
                        spaceHeight = 4, spaceWidth = 4)
                    Column(horizontalAlignment = Alignment.CenterHorizontally//, modifier = Modifier.fillMaxWidth(0.5f)
                    ) {
                        Row {
                            MoveButton(x = -1, y = 0, game = game, "<")
                            RotateButton((PI / 2).toFloat(), game = game, "R")
                            MoveButton(x = 1, y = 0, game = game, ">")
                        }
                        MoveButton(x = 0, y = 1, game = game, "v")
                    }
                    Box(modifier = Modifier
                        .fillMaxWidth(0.3f)
                        .fillMaxHeight(), contentAlignment = Alignment.Center) {
                        ScoreText(game, update)
                    }
                }
            }
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                LoseText(game, update)
            }
        }
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        when(keyCode){
            KeyEvent.KEYCODE_DPAD_DOWN -> game.moveFigure(0,2)
            KeyEvent.KEYCODE_DPAD_LEFT -> game.moveFigure(-1,0)
            KeyEvent.KEYCODE_DPAD_RIGHT -> game.moveFigure(1,0)
            KeyEvent.KEYCODE_W -> game.rotateFigure()
        }
        return super.onKeyDown(keyCode, event)
    }
    //override override
}

