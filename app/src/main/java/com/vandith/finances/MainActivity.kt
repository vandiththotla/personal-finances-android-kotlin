package com.vandith.finances

import android.content.Context
import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val rgType = findViewById<RadioGroup>(R.id.rgType)
        val etAccount = findViewById<EditText>(R.id.etAccount)
        val etBalance = findViewById<EditText>(R.id.etBalance)
        val etRate = findViewById<EditText>(R.id.etRate)
        val etPayment = findViewById<EditText>(R.id.etPayment)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)

        val prefs = getSharedPreferences("finances", Context.MODE_PRIVATE)

        // restore
        etAccount.setText(prefs.getString("account", ""))
        etBalance.setText(prefs.getString("balance", ""))
        etRate.setText(prefs.getString("rate", ""))
        etPayment.setText(prefs.getString("payment", ""))
        val type = prefs.getString("type", "checking")
        if (type == "savings") rgType.check(R.id.rbSavings) else rgType.check(R.id.rbChecking)

        btnSave.setOnClickListener {
            val typeStr = if (rgType.checkedRadioButtonId == R.id.rbSavings) "savings" else "checking"
            prefs.edit()
                .putString("type", typeStr)
                .putString("account", etAccount.text.toString())
                .putString("balance", etBalance.text.toString())
                .putString("rate", etRate.text.toString())
                .putString("payment", etPayment.text.toString())
                .apply()
            tvStatus.text = "Saved locally (SharedPreferences)."
            Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show()
        }

        btnClear.setOnClickListener {
            etAccount.setText(""); etBalance.setText(""); etRate.setText(""); etPayment.setText("")
            tvStatus.text = ""
        }
    }
}
