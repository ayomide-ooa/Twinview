package com.ooadev.twinview.ui

import kotlinx.coroutines.delay

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import android.widget.Toast
import com.ooadev.twinview.ui.theme.MyComposeApplicationTheme
import com.ooadev.twinview.usb.UsbHelper

@Composable
fun HomeScreen() {

    val context = LocalContext.current
    
    val usbHelper = remember { UsbHelper(context) }
    var usbCount by remember { mutableStateOf(0) }

    var ipAddress by remember { mutableStateOf("") }

    var message by remember { mutableStateOf("") }
    
    //var countdown by remember { mutableStateOf(10) }
    
    //var loading by remember { mutableStateOf(false) }
    
    //var countMessage by remember { mutableStateOf() }
    
    /*LaunchedEffect(Unit) {
        while(countdown > 0) {
        delay(500)
        countdown--
        }
        loading = false
    }*/
    
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
        ) {
        ElevatedCard(
            onClick= { },
            modifier = Modifier.padding(25.dp)            
        ){
            Column(
                modifier= Modifier.padding(30.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text= "Screen Copy",
                style= MaterialTheme.typography.headlineMedium )
            Spacer(modifier= Modifier.height(20.dp))
            
            //Input box to get the Ipaddress to connect to other deivce tcp/ip
            OutlinedTextField(
                value = ipAddress,
                onValueChange= { ipAddress= it },
                label= { Text("Enter device IP address")})
                Spacer(modifier= Modifier.height(20.dp))
            
            //connected state mode message  
            Text(message)     
            Spacer(modifier= Modifier.height(20.dp))
                
            Button (
                onClick= {
                    Toast.makeText(
                        context,
                        "Connecting...",
                        Toast.LENGTH_SHORT ).show()
                }
            ) { Text("Connect Device") }
            
            
            Button( onClick= { usbCount= usbHelper.getDeviceCount()
                 
             } ) { Text("Check USB") }
            
            Text(text= "Device Found: $usbCount")
    }
    }}
}
