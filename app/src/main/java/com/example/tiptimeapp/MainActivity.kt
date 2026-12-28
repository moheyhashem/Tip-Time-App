package com.example.tiptimeapp

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tiptimeapp.databinding.ActivityMainBinding
import com.google.android.material.snackbar.BaseTransientBottomBar
import com.google.android.material.snackbar.Snackbar
import kotlin.math.round

class MainActivity : AppCompatActivity() {
    var total = 0.0
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        total = savedInstanceState?.getDouble("total") ?: 0.0
        binding.resultTv.text = total.toString()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.btn.setOnClickListener {
            val cost = binding.costEt.text.toString().toDouble()
            val tip = when (binding.group.checkedRadioButtonId) {
                R.id.amazing_rb -> 0.2
                R.id.good_rb -> 0.18
                else -> 0.15
            }
            total = cost + (cost * tip)
            if (binding.roundTipSwitch.isChecked)
                total = round(total)
            binding.resultTv.text = ("$$total")
            Snackbar
                .make(binding.root, "Reset Everything", BaseTransientBottomBar.LENGTH_INDEFINITE)
                .setAction("proceed"){
                    binding.costEt.text?.clear()
                    binding.group.check(R.id.amazing_rb)
                    binding.roundTipSwitch.isChecked=true
                    binding.resultTv.text = "Tip Amount"
                }
                .show()
        }
    }


    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putDouble("total", total)
    }
}