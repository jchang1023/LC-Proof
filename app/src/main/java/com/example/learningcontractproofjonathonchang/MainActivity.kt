package com.example.learningcontractproofjonathonchang

import android.R.attr.contentDescription
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learningcontractproofjonathonchang.ui.theme.LearningContractProofJonathonChangTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningContractProofJonathonChangTheme {
                //name just entered in insertion bar
                var name by remember {
                    mutableStateOf("")
                }
                //list of names
                var names by remember {
                    mutableStateOf(listOf<String>())
                }
                Column(
                    verticalArrangement = Arrangement.Top,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        //Creates bar for text insertion
                        OutlinedTextField(
                            value = name,
                            onValueChange = { text ->
                                name = text

                            },
                            modifier = Modifier.weight(1f)
                        )
                        //Add spacing between 'add' button and name insertion
                        Spacer(modifier = Modifier.width(16.dp))

                        //'add' button
                        Button({
                            if(name.isNotBlank()) {
                                //Add name to names list
                                names = names + name

                                //reset name in the insertion bar to blank
                                name = ""

                            }
                        }) {
                            Text(text = "Add")
                        }
                    }
                    //Calls composable
                    NameList(names)


                }

            }
        }
    }
}
//Reusable componenet for other needs
//Column to dispaly names
@Composable
fun NameList(
    names: List<String>,
    modifier: Modifier = Modifier
) {
    //Column that displays names added to 'names' list
    LazyColumn {
        items(names) {currentName ->
            Text(text = currentName,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
            //Add divider into names dispaly list
            Divider()
        }
    }

}

//quick comment

