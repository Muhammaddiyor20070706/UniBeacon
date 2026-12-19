package com.example.unibeacon.Presentation.UI

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.unibeacon.R

@Composable
fun DirectoryUI(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp)
    ) {
        item {
            Column(
                modifier.fillMaxWidth()
            ) {
                Text(
                    stringResource(R.string.faculty_presence),
                    fontSize = 20.sp,
                    modifier=modifier,
                    color= MaterialTheme.colorScheme.primary
                )
                Spacer(modifier.height(20.dp))
                SearchBox()
                Spacer(modifier.height(20.dp))
                LazyRow(
                    modifier.fillMaxWidth()
                ) {

                }

            }
        }
    }
}

@Composable
fun SearchBox(modifier: Modifier = Modifier) {
    val text= rememberTextFieldState()
    TextField(
        state =text,
        shape = MaterialTheme.shapes.large,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 12.dp),
        placeholder = {Text(stringResource(R.string.search_professor_course_or_hall))},

    )
}