package id.ac.polbeng.eggynanda.intentexample4

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.net.Uri
import android.view.Menu
import android.view.MenuItem

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setSupportActionBar(findViewById(R.id.my_toolbar))
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menu?.add("Web")
        menu?.add("Map")
        menu?.add("Phone Number")
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        lateinit var intent: Intent
        val uri: Uri

        when (item.toString()) {
            "Web" -> {
                uri = Uri.parse("https://www.polbeng.ac.id")
                intent = Intent(Intent.ACTION_VIEW, uri)
            }
            "Map" -> {
                uri = Uri.parse("geo:1.4686296,102.1227118")
                intent = Intent(Intent.ACTION_VIEW, uri)
            }
            "Phone Number" -> {
                uri = Uri.parse("tel:+6276624566")
                intent = Intent(Intent.ACTION_DIAL, uri)
            }
            else -> return super.onOptionsItemSelected(item)
        }

        startActivity(intent)
        return true
    }
}
