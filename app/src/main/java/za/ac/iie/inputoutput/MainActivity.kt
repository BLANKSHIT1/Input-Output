package za.ac.iie.inputoutput

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Switch
import android.widget.EditText
import android.widget.TextView
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("UseSwitchCompatOrMaterialCode")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val zuluSwitch = findViewById<Switch>(R.id.zuluSwitch)
        val nameEditText = findViewById<EditText>(R.id.NameEditText)
        val tvshow = findViewById<TextView>(R.id.tvShow)
        val clickmeButton = findViewById<Button>(R.id.ClickmeButton)

        clickmeButton?.setOnClickListener {
            var greeting: String
            if (zuluSwitch.isChecked) {
                greeting = "Sawubona, ${nameEditText.text}!"
            } else {
                if (nameEditText.text.toString() == "") {
                    greeting = "Yo, ${nameEditText.text}!"
                } else {
                    greeting = "Greeting, ${nameEditText.text}"
                }
                tvshow.text = greeting
            }















            setContentView(R.layout.activity_main)
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }
}