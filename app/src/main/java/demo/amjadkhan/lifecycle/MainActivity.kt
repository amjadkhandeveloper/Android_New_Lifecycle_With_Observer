package demo.amjadkhan.lifecycle

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import demo.amjadkhan.lifecycle.observers.MyObserver
import demo.amjadkhan.lifecycle.ui.theme.LifeCycleTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    lateinit var myLifecycleOwner: LifecycleOwner;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        myLifecycleOwner = this
        myLifecycleOwner.lifecycle.addObserver(MyObserver());

        enableEdgeToEdge()
        setContent {
            LifeCycleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }

        Log.d("LifecycleDemo", "MainActivity onCreate")
    }

    override fun onStart() {
        super.onStart()
        Log.d("LifecycleDemo", "MainActivity onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LifecycleDemo", "MainActivity onResume")


        //        1. LifecycleScope (Activity/Fragment)
        //        Runs coroutines tied to the UI lifecycle.
        //        dies when activity dies
        //        good for UI-level work
        //        cancels automatically

        lifecycleScope.launch {
            Log.d("Demo","This runs when on resume called and launch coroutine from onResume() method")

            // This coroutine will automatically cancel when the activity is destroyed
            Log.d("MainActivity", "Coroutine launched")
            // Adding a delay to demonstrate the coroutine behavior
            delay(2000)
            // This line will be executed after the delay
            Log.d("MainActivity", "Coroutine finished")
        }
    }

    override fun onPause() {
        super.onPause()
        Log.d("LifecycleDemo", "MainActivity onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LifecycleDemo", "MainActivity onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("LifecycleDemo", "MainActivity onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LifecycleDemo", "MainActivity onDestroy")
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LifeCycleTheme {
        Greeting("Android")
    }
}