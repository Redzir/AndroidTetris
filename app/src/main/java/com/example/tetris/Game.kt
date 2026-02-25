package com.example.tetris

import androidx.compose.runtime.remember
import kotlinx.coroutines.delay


class Game(heigh : Int, width : Int) : IDrawable {
    private var _heigh : Int
    private var _width : Int

    private var _startPositionX : Int
    private var _startPositionY : Int = 0

    private var _space : Array<Array<Boolean>>
    private var _figure : Figure
    var NextFigure : Figure
    var Score : Int = 0
    var IsLose : Boolean = false

    init {
        _heigh = heigh;
        _width = width;

        _startPositionX=_width/2

        _space = Array(_heigh) {Array(_width) {false} }

        _figure = Figure(_startPositionX,_startPositionY)
        NextFigure = Figure(_startPositionX,_startPositionY)
        _figure.display(_space)
    }

    override fun getSpace() : Array<Array<Boolean>>{
        return _space
    }
    fun update() {
        if (!IsLose && !_figure.move(_space,y=1)) {
            fullLine()
            if(isLose()){
                IsLose = true
            }
            _figure = NextFigure.clone()
            _figure.display(_space)
            NextFigure.replace(Figure(_startPositionX,_startPositionY))

        }
    }
    private fun isLose() : Boolean{
        return _space[0].any { x -> x }
    }
    private fun fullLine(){
        for (row in 0.._space.size-1){
            if (_space[row].all { x -> x }) {
                for (r in 0..row-1){
                    _space[row-r]=_space[row-r-1]
                }
                _space[0]=Array(_space[0].size){false}
                Score++
            }
        }
    }

    fun moveFigure(x : Int, y : Int){
        if (!IsLose){
            _figure.move(_space,x,y)
        }

    }

    fun rotateFigure(){
        if (!IsLose) {
            _figure.rotate(_space)
        }
    }
}