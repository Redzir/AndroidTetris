package com.example.tetris

import android.util.Log
import java.util.Calendar
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

class Figure(x : Int, y : Int) : IDrawable {
    var X : Int = 0
    var Y : Int = 0

    private var _shape : Array<Array<Boolean>>

    private var _rotateCenter : Array<Float> = arrayOf(1f,1f)

    init {
        _shape = Array(4){Array(4){false}}
        X = x
        Y = y

        setRandomShape()
        offset(x,y)
    }

    private fun offset(x : Int, y: Int){
        for (i in _shape){
            if (i.any { x -> x }){
                Y--
            }
        }
    }
    fun clone() : Figure {
        val newFigure = Figure(X,0)
        newFigure.Y=0
        newFigure._shape = _shape.copyOf()
        newFigure.offset(X,Y)
        newFigure._rotateCenter=_rotateCenter
        return newFigure
    }
    fun replace(figure : Figure){
        X=figure.X
        Y=figure.Y
        _rotateCenter=figure._rotateCenter
        _shape = figure._shape.copyOf()
    }

    override fun getSpace(): Array<Array<Boolean>> {
        return _shape
    }

    private fun setRandomShape(){
        val random = Random(Calendar.getInstance().get(Calendar.MILLISECOND))
        val randInt = random.nextInt(7)
        _rotateCenter = arrayOf(1f,1f)
        when(randInt){
            0 -> {
                _shape = arrayOf(
                    arrayOf(false,false,false,false),
                    arrayOf(true,true,true,true),
                    arrayOf(false,false,false,false),
                    arrayOf(false,false,false,false)
                )
            }
            1 -> {
                _shape = arrayOf(
                    arrayOf(true,true,false,false),
                    arrayOf(false,true,true,false),
                    arrayOf(false,false,false,false),
                    arrayOf(false,false,false,false)
                )
            }
            2 -> {
                _shape = arrayOf(
                    arrayOf(true,true,false,false),
                    arrayOf(true,true,false,false),
                    arrayOf(false,false,false,false),
                    arrayOf(false,false,false,false)
                )
                _rotateCenter = arrayOf(0.5f,0.5f)
            }
            3 -> {
                _shape = arrayOf(
                    arrayOf(true,true,false,false),
                    arrayOf(true,false,false,false),
                    arrayOf(true,false,false,false),
                    arrayOf(false,false,false,false)
                )
            }
            4 -> {
                _shape = arrayOf(
                    arrayOf(true,false,false,false),
                    arrayOf(true,true,false,false),
                    arrayOf(true,false,false,false),
                    arrayOf(false,false,false,false)
                )
            }
            5 -> {
                _shape = arrayOf(
                    arrayOf(true,false,false,false),
                    arrayOf(true,false,false,false),
                    arrayOf(true,true,false,false),
                    arrayOf(false,false,false,false)
                )
            }
            6 -> {
                _shape = arrayOf(
                    arrayOf(true,false,false,false),
                    arrayOf(true,true,false,false),
                    arrayOf(false,true,false,false),
                    arrayOf(false,false,false,false)
                )
            }
        }
    }

    private fun isValidPoint(space : Array<Array<Boolean>>, x : Int=0, y: Int = 0) : Boolean {
        if (x < 0 || x > space[0].size-1 || y > space.size-1 || (y>=0 && (space[y][x] && ((y - Y)>3 || (x - X)>3 || (x-X)<0 || !_shape[y - Y][x - X])))){
            return false
        }
        return true
    }

    fun rotate(space : Array<Array<Boolean>>) : Boolean{
        fun offset(x : Int) : Int{
            if (x<0){
                return 4+x
            }
            else {
                return x
            }
        }
        var newX : Int
        var newY : Int

        var newShape = Array(4){Array(4){false}}

        for (x in 0.._shape[0].size-1){
            for (y in 0.._shape.size-1){
                if (_shape[y][x]) {
                    newX = offset((_rotateCenter[0]-(y-_rotateCenter[1])).toInt())

                    newY = offset((_rotateCenter[1]+(x-_rotateCenter[0])).toInt())

                    if (isValidPoint(space, X+newX, Y+newY)) {
                        newShape[newY][newX] = _shape[y][x]
                    }
                    else {
                        return false
                    }
                }
            }
        }
        display(space,false)
        _shape=newShape
        display(space)
        return true
    }
    fun move(space : Array<Array<Boolean>>, x : Int=0, y: Int = 0) : Boolean{
        for (j in 0.._shape.size-1) {
            for (i in 0.._shape[0].size - 1) {
                if (_shape[j][i] && !isValidPoint(space, X+x+i, Y+y+j)){
                    return false
                }
            }
        }
        display(space,false)
        X+=x
        Y+=y

        display(space)
        return true
    }
    fun display(space : Array<Array<Boolean>>, value : Boolean = true){
        for (y in 0.._shape.size-1){
            for (x in 0.._shape[0].size-1){
                if (_shape[y][x] && y+Y>=0){
                    space[Y+y][X+x]=_shape[y][x]&&value
                }
            }
        }
    }
}