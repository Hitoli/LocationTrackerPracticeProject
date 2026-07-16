package ai.hok.locationtrackerpracticeproject

import android.os.Bundle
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
import ai.hok.locationtrackerpracticeproject.ui.theme.LocationTrackerPracticeProjectTheme
import android.Manifest
import android.app.ComponentCaller
import android.content.Intent
import android.content.pm.PackageManager
import android.util.Log
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.PermissionChecker
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices

class MainActivity : ComponentActivity() {

    private lateinit var fusedLocationProvider : FusedLocationProviderClient

    private val requestLocationPermission = registerForActivityResult(ActivityResultContracts.RequestPermission()){
        granted ->
        if (granted){
            checkLastLocation()
        }else{
            Log.e("LOCATION_PRINTING", "Permission not granted")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {

        fusedLocationProvider = LocationServices.getFusedLocationProviderClient(this)
        when{

            ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)== PackageManager.PERMISSION_GRANTED ->{
                checkLastLocation()
            }

            ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.ACCESS_FINE_LOCATION) -> {
                // In a real app, show an educational UI here explaining why the permission is needed
                requestLocationPermission.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            }

            else -> {
                requestLocationPermission.launch(Manifest.permission.ACCESS_FINE_LOCATION)

            }
        }

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LocationTrackerPracticeProjectTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
    fun checkLastLocation(){
        if(ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED){
            fusedLocationProvider.lastLocation.addOnSuccessListener { location ->
                if (location != null) {
                    Log.e("LOCATION_PRINTING", "${location.longitude}, ${location.latitude}")
                }
            }
        }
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
    LocationTrackerPracticeProjectTheme {
        Greeting("Android")
    }
}