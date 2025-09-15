package com.sedakarana.datastoreapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun Main() {

    val dataStore = rememberDataStore()
    val appPref = AppPref(dataStore)
    val count = remember { mutableStateOf(0) }
    LaunchedEffect(key1 = true) {
        CoroutineScope(Dispatchers.Main).launch {
            var myCount = appPref.readCount()
            count.value = ++myCount
            appPref.storeCount(count.value)


            appPref.storeName("Seda")
            appPref.storeCity(27)
            appPref.storeStatus(true)
            val list = HashSet<String>()
            list.add("Kotlin")
            list.add("Java")
            list.add("Jetpack Compose")
            list.add("Compose Multiplatform")
            appPref.storeList(list)

            val name = appPref.readName()
            println("USER NAME: $name")
            val city = appPref.readCity()
            println("USER CITY: $city")
            val status = appPref.readStatus()
            println("USER STATUS: $status")
            val user_info = appPref.readList()
            if (user_info != null) {
                for (a in user_info) {
                    println("USER LIST: $a")
                }
            }


        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Count: ${count.value}",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )
    }
}