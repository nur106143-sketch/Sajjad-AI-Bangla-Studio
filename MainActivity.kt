package com.sajjad.aibanglastudio

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { StudioScreen() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudioScreen() {
    var selectedFile by remember { mutableStateOf<Uri?>(null) }
    var fileName by remember { mutableStateOf("এখনো কোনো ফাইল বাছাই করা হয়নি") }
    var sourceLanguage by remember { mutableStateOf("স্বয়ংক্রিয়ভাবে শনাক্ত") }
    var outputMode by remember { mutableStateOf("বাংলা ডাবিং + সাবটাইটেল") }
    var status by remember { mutableStateOf("শুরু করার জন্য একটি ভিডিও বা অডিও ফাইল বাছাই করুন।") }

    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            selectedFile = uri
            fileName = uri.lastPathSegment ?: "ফাইল নির্বাচন করা হয়েছে"
            status = "ফাইল নির্বাচন হয়েছে। AI অনুবাদ চালাতে সার্ভার সংযোগ প্রয়োজন।"
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = androidx.compose.ui.graphics.Color(0xFF8B7CFF),
        background = androidx.compose.ui.graphics.Color(0xFF10111A),
        surface = androidx.compose.ui.graphics.Color(0xFF1B1D2A)
    )) {
        Surface(Modifier.fillMaxSize()) {
            Column(
                Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("SAJJAD AI", style = MaterialTheme.typography.headlineMedium)
                Text("BANGLA STUDIO", style = MaterialTheme.typography.titleLarge)
                Text("পৃথিবীর বিভিন্ন ভাষা থেকে বাংলায় অনুবাদ ও ডাবিং")
                Card {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("১. ভিডিও বা গান নির্বাচন করুন", style = MaterialTheme.typography.titleMedium)
                        Button(onClick = { picker.launch(arrayOf("video/*", "audio/*")) }) {
                            Text("ফাইল নির্বাচন করুন")
                        }
                        Text(fileName, style = MaterialTheme.typography.bodySmall)
                    }
                }
                Card {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("২. মূল ভাষা", style = MaterialTheme.typography.titleMedium)
                        var expanded by remember { mutableStateOf(false) }
                        ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                            OutlinedTextField(
                                value = sourceLanguage, onValueChange = {}, readOnly = true,
                                modifier = Modifier.menuAnchor().fillMaxWidth(),
                                label = { Text("ভাষা") }
                            )
                            ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                                listOf("স্বয়ংক্রিয়ভাবে শনাক্ত", "ইংরেজি", "হিন্দি", "আরবি", "কোরিয়ান", "জাপানি", "অন্যান্য").forEach {
                                    DropdownMenuItem(text = { Text(it) }, onClick = {
                                        sourceLanguage = it; expanded = false
                                    })
                                }
                            }
                        }
                    }
                }
                Card {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("৩. আউটপুট", style = MaterialTheme.typography.titleMedium)
                        listOf("বাংলা ডাবিং + সাবটাইটেল", "শুধু বাংলা ডাবিং", "শুধু বাংলা সাবটাইটেল").forEach {
                            Row {
                                RadioButton(selected = outputMode == it, onClick = { outputMode = it })
                                Text(it, modifier = Modifier.padding(top = 12.dp))
                            }
                        }
                        Text("মুভির সংলাপের অর্থ ও আবেগ, এবং গানের কথা ও সুর যতটা সম্ভব অক্ষুণ্ণ রাখার লক্ষ্য।")
                    }
                }
                Button(
                    onClick = {
                        status = if (selectedFile == null) "আগে একটি ভিডিও বা অডিও ফাইল নির্বাচন করুন।"
                        else "প্রোটোটাইপ প্রস্তুত: AI ডাবিং চালাতে নিরাপদ ব্যাকএন্ড ও অনুবাদ/ভয়েস API যুক্ত করতে হবে।"
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("বাংলায় রূপান্তর শুরু") }
                Card {
                    Column(Modifier.padding(16.dp)) {
                        Text("অবস্থা", style = MaterialTheme.typography.titleMedium)
                        Text(status)
                    }
                }
                Text(
                    "প্রাথমিক সংস্করণ: ফাইল নির্বাচন ও অ্যাপের ইন্টারফেস তৈরি। প্রকৃত অনুবাদ, কণ্ঠ তৈরি, সুর-সামঞ্জস্য ও ভিডিও এক্সপোর্ট এখনো সংযুক্ত নয়।",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
