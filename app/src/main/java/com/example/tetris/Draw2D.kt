package com.example.tetris

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tetris.ui.theme.TetrisGreen


@Composable
fun Renderer(modifier: Modifier, drawable : IDrawable, spaceHeight : Int, spaceWidth : Int){
    var renderUpdate by remember {
        mutableStateOf(false)
    }
    Canvas(modifier= modifier){
        var cellSize : Int = 0

        var sideBorderSize : Float = 0f
        var downBorderSize : Float = 0f


        if (spaceHeight > spaceWidth) {
                cellSize = (size.height / spaceHeight).toInt()
                sideBorderSize = (size.width - spaceWidth*cellSize) / 2f
                downBorderSize = (size.height % spaceHeight) * 1f
        }
        else {
            cellSize = (size.width / spaceWidth).toInt()
            sideBorderSize = (size.width % spaceWidth) / 2f
            downBorderSize = (size.height - spaceHeight * cellSize) * 1f
        }

        drawRect(
            color = Color.Black,
            topLeft = Offset(0f, 0f),
            size = Size(sideBorderSize, size.height*1f)
        )
        drawRect(
            color = Color.Black,
            topLeft = Offset(size.width-sideBorderSize, 0f),
            size = Size(size.width*1f, size.height*1f)
        )
        drawRect(
            color = Color.Black,
            topLeft=Offset(0f, size.height-downBorderSize),
            size= Size(size.width*1f, size.height*1f)
        )

        val whiteCellOffset : Int = 5
        val inputCellOffset : Int = 10
        val space = drawable.getSpace()
        for(y in 0..space.size-1) {
            for (x in 0..space[0].size - 1) {
                if (space[y][x]) {
                    drawRect(
                        topLeft = Offset(
                            x * cellSize * 1f + 1 + sideBorderSize,
                            y * cellSize * 1f + 1
                        ),
                        size = Size(cellSize * 1f - 1, cellSize * 1f - 1),
                        color = Color.Red
                    )
                    drawRect(
                        topLeft = Offset(
                            x * cellSize * 1f + whiteCellOffset + sideBorderSize,
                            y * cellSize * 1f + whiteCellOffset
                        ),
                        size = Size(
                            cellSize * 1f - whiteCellOffset * 2 - 1,
                            cellSize * 1f - whiteCellOffset * 2 - 1
                        ),
                        color = Color.White
                    )
                    drawRect(
                        topLeft = Offset(
                            x * cellSize * 1f + inputCellOffset + sideBorderSize,
                            y * cellSize * 1f + inputCellOffset
                        ),
                        size = Size(
                            cellSize * 1f - inputCellOffset * 2 - 1,
                            cellSize * 1f - inputCellOffset * 2 - 1
                        ),
                        color = Color.Red
                    )
                }
            }
            renderUpdate=!renderUpdate
        }
    }
}

@Composable
fun ControlButton(onClick:()->Unit, text : String){
    ElevatedButton(onClick = onClick) {
        Text(text)
    }
}

@Composable
fun MoveButton(x : Int, y: Int, game:Game, text : String){
    ControlButton(
        {
            game.moveFigure(x, y)
        }
        ,text)
}

@Composable
fun RotateButton(angle : Float, game: Game, text : String){
    ControlButton(
        {
            game.rotateFigure()
        }
        ,text)
}

@Composable
fun ScoreText(game : Game, update : Boolean) {
    Text(
        game.Score.toString(),
        fontSize = 25.sp,
        color = Color.White
    )
}

@Composable
fun LoseText(game : Game, update : Boolean){
    if (game.IsLose) {
        Text(
            "ВЫ ПРОИГРАЛИ",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
