package com.example.navigationatividade

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@SuppressLint("RememberReturnType")
@Composable
fun HomeScreen(navController: NavController){

    //Variavel que armazenará a nova tarefa
    var novatarefa by remember { mutableStateOf("") }
    var adicionaTarefa by remember { mutableStateOf("") }
    var apagar by remember { mutableStateOf("") }

    //Array contendo as tarefas
    var TarefaLista = remember { mutableStateListOf<String>()}
    var TarefaConcluida = remember {mutableStateListOf<String>()}

    //Variavel para controlar o Menu
    var statusMenu by remember {mutableStateOf( "novatarefa")};

    Column (modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally){
        //cabeçalho
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF9118C9))
                .size(60.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center
        ) {
            Text("    Tarefas",
                color = Color.White,
                fontSize = 25.sp)

        }
        //input     botao
        Column (modifier = Modifier){
            OutlinedTextField(
                value = novatarefa,
                onValueChange = {texto -> novatarefa = texto},
                label = { Text("Digite a sua tarefa...") })
        }
        Spacer(modifier = Modifier.height(15.dp))
        Column {

            //Botoes
            Row {
                Button(colors = ButtonDefaults.buttonColors(Color(0xFFAE31E8)),
                    shape = RoundedCornerShape(10.dp),
                    onClick = {
                        if (novatarefa.isNotEmpty()) {
                            TarefaLista.add(novatarefa)
                            novatarefa = ""
                        }
                    })
                {
                    Text(text = "Adicionar Tarefa", color = Color.White)

                }
                Spacer(modifier = Modifier.fillMaxWidth(0.35f))

                Button(
                    onClick = { novatarefa = ""  },
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red
                    )
                ) {
                    Text(text = "Apagar", color = Color.White)

                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
        //textos Tarefas
        Row (modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly){
            Text("Tarefas a fazer",
                modifier = Modifier.clickable {statusMenu = "novatarefa"},
                fontSize = 23.sp,
                fontWeight = if (statusMenu == "novatarefa") {
                    FontWeight.Bold

                }else{FontWeight.Normal},

            )
            Text(text = "Tarefas Concluidas", modifier = Modifier.clickable {statusMenu = "ConcluidaTarefa"},
                fontWeight = if (statusMenu == "novatarefa") {
                    FontWeight.Normal
                }else{
                    FontWeight.Bold
                     },
                fontSize = 23.sp

            )
        }
        HorizontalDivider(modifier = Modifier.padding(vertical = 15.dp, horizontal = 20.dp))
        LazyColumn (modifier = Modifier.fillMaxWidth()) {
            if (statusMenu == "novatarefa") {
                itemsIndexed(TarefaLista) { indice, tarefa ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {

                        Text(text = "$indice - $tarefa")


                        Icon(imageVector = Icons.Default.Check,
                            contentDescription = "Check",
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                                .background(Color(0xFF20BD25))
                                .clickable {
                                    TarefaConcluida.add(tarefa)
                                    TarefaLista.removeAt(indice)
                                })


                        Icon(imageVector = Icons.Default.Clear,
                            contentDescription = "Delete",
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                                .background(Color(0xFFC91818))
                                .clickable {

                                    TarefaLista.removeAt(indice)
                                })
                        Spacer(modifier = Modifier.height(45.dp))
                    }

                }
            } else {
                itemsIndexed(TarefaConcluida) { indice, tarefa ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly


                    ) {

                        Text(text = "$indice - $tarefa")

                        Icon(imageVector = Icons.Default.Clear,
                            contentDescription = "Delete",
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                                .background(Color(0xFFC91818))
                                .clickable {
                                    TarefaConcluida.removeAt(indice)
                                })
                        Spacer(modifier = Modifier.height(25.dp))
                    }

                }
            }
        }
        Spacer(modifier = Modifier.height(45.dp))
        Button(
            colors = ButtonDefaults.buttonColors(Color(0xFFAE31E8)),
            shape = RoundedCornerShape(10.dp),
            onClick = { navController.navigate("Login")}) {
            Text("Sair")
        }
    }
}
