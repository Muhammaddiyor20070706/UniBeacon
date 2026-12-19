package com.example.unibeacon.Presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.unibeacon.Data.Screens

@Composable
fun MainControl(){
    var currentdestination: Screens= Screens.DirectoryScreen
    Scaffold(
        topBar = {//Top bar
            if (currentdestination==Screens.DirectoryScreen){

            }else if (currentdestination== Screens.MyVisibilityScreen){

            }else if (currentdestination==Screens.DetailedWhereScreen){

            }else if (currentdestination==Screens.DetailedMyVisibleScreen){

            }
        },
        bottomBar = {//Bottom appbar
            if (
                currentdestination== Screens.DirectoryScreen
                || currentdestination== Screens.MyVisibilityScreen
                ){

            }
        },
        modifier = Modifier.fillMaxSize()
    ) {innerpadding->


    }
}