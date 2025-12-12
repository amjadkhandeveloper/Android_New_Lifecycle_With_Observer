package demo.amjadkhan.lifecycle.observers

import android.util.Log
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner

class MyObserver : DefaultLifecycleObserver{


    override fun onCreate(owner: LifecycleOwner) {
        Log.d("LifecycleDemo", "MyObserver onCreate")
    }

    override fun onStart(owner: LifecycleOwner) {
        Log.d("LifecycleDemo", "MyObserver onStart")
    }

    override fun onResume(owner: LifecycleOwner) {
        Log.d("LifecycleDemo", "MyObserver onResume")
    }

    override fun onPause(owner: LifecycleOwner) {
        Log.d("LifecycleDemo", "MyObserver onPause")
    }

    override fun onStop(owner: LifecycleOwner) {
        Log.d("LifecycleDemo", "MyObserver onStop")
    }

    override fun onDestroy(owner: LifecycleOwner) {
        Log.d("LifecycleDemo", "MyObserver onDestroy")
    }


}