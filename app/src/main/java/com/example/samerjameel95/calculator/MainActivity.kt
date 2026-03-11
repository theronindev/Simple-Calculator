package com.example.samerjameel95.calculator

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.media.MediaPlayer
import android.view.View
import android.widget.Button
import com.example.samerjameel95.calculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    var isNewOper = true
    fun buClickEvent(view: View){
        if (isNewOper){
            binding.txtShow.text = ""
        }
        isNewOper=false

        var tvShow:String = binding.txtShow.text.toString()
        val buSelect = view as Button
        
        when(buSelect.id){
            R.id.bu0 -> {tvShow+="0"}
            R.id.bu1 -> {tvShow+="1"}
            R.id.bu2 -> {tvShow+="2"}
            R.id.bu3 -> {tvShow+="3"}
            R.id.bu4 -> {tvShow+="4"}
            R.id.bu5 -> {tvShow+="5"}
            R.id.bu6 -> {tvShow+="6"}
            R.id.bu7 -> {tvShow+="7"}
            R.id.bu8 -> {tvShow+="8"}
            R.id.bu9 -> {tvShow+="9"}
            R.id.buPlSu -> {tvShow = if (tvShow.startsWith("-")) tvShow.substring(1) else "-$tvShow"}
            R.id.buDot -> {tvShow+="."}
        }
        binding.txtShow.text = tvShow
    }

    var oldNum = ""
    var op = "+"
    fun buOperEvent(view: View){
        oldNum = binding.txtShow.text.toString()
        isNewOper = true
        val buSelect = view as Button
        when(buSelect.id){
            R.id.buPlus -> {op = "+"}
            R.id.buSub -> {op = "-"}
            R.id.buDiv -> {op = "/"}
            R.id.buMul -> {op = "*"}
        }
    }

    fun buEqualEvent(view: View){
        val newNum = binding.txtShow.text.toString()
        var finalNum:Double?=null
        when(op){
            "/" -> {finalNum = oldNum.toDouble() / newNum.toDouble()}
            "+" -> {finalNum = oldNum.toDouble() + newNum.toDouble()}
            "-" -> {finalNum = oldNum.toDouble() - newNum.toDouble()}
            "*" -> {finalNum = oldNum.toDouble() * newNum.toDouble()}
        }
        binding.txtShow.text = finalNum.toString()
        isNewOper = true
    }

    fun buClear(view: View) {
        // R.raw.numbers might not exist, but keeping the logic as requested
        // val mp = MediaPlayer.create(this, R.raw.numbers)
        // mp.start()
        isNewOper = true
        binding.txtShow.text = "0"
    }
}
