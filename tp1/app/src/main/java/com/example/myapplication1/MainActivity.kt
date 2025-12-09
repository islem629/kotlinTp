package com.example.myapplication1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    lateinit var chkAndro: CheckBox
    lateinit var chkMicro: CheckBox
    lateinit var btnAffich: Button
    lateinit var radSpecialityType: RadioGroup
    lateinit var radDSI: RadioButton
    lateinit var radRSI: RadioButton
    lateinit var radSEM: RadioButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        chkAndro = findViewById(R.id.chkAndroid)
        chkMicro = findViewById(R.id.chkMicrosoft)
        btnAffich = findViewById(R.id.btnAffich)
        radSpecialityType = findViewById(R.id.radioGroupSpecialiteType)
        radDSI = findViewById(R.id.radDsi)
        radRSI = findViewById(R.id.radRsi)
        radSEM = findViewById(R.id.radSem)

        btnAffich.setOnClickListener {
            var msg = "Spécialité "
            var option = " club"

            if (chkAndro.isChecked) option += " Android"
            if (chkMicro.isChecked) option += " Microsoft"

            if (radDSI.isChecked) msg += "DSI" + option
            if (radRSI.isChecked) msg += "RSI" + option
            if (radSEM.isChecked) msg += "SEM" + option

            Toast.makeText(applicationContext, msg, Toast.LENGTH_LONG).show()
        }
    }
}