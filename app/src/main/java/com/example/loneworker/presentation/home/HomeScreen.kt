package com.example.loneworker.presentation.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.loneworker.R
import com.example.loneworker.presentation.navigation.Screen
import com.example.loneworker.ui.theme.CUSTOM_MARGIN
import com.example.loneworker.ui.theme.DarkBlue
import com.example.loneworker.ui.theme.LightBlue
import com.example.loneworker.ui.theme.MEDIUM_MARGIN
import com.example.loneworker.ui.theme.SMALL_MARGIN
import com.example.loneworker.ui.theme.VERY_SMALL_MARGIN
import com.example.loneworker.util.CustomButtonLoneWorker
import com.example.loneworker.util.TextFieldLoneWorker


@Composable
fun HomeScreen(navController: NavHostController) {


    var username by remember {
        mutableStateOf("")
    }

    var location by remember {
        mutableStateOf("")
    }

    var timer by remember {
        mutableStateOf("")
    }


    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Screen.TIMER_SCREEN.route)
                },
                containerColor = DarkBlue
            ) {
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = "Add",
                    tint = Color.White
                )
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            Box(
                modifier = Modifier
                    .wrapContentSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                Image(
                    painter = painterResource(id = R.drawable.worker_img),
                    contentDescription = "My Image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                )
            }

            Text(
                modifier = Modifier
                    .padding(top = CUSTOM_MARGIN)
                    .fillMaxWidth(),
                text = stringResource(R.string.setup_your_alert),
                textAlign = TextAlign.Center,
                color = DarkBlue,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                modifier = Modifier
                    .padding(top = SMALL_MARGIN)
                    .fillMaxWidth(),
                text = stringResource(R.string.fill_in_the_details),
                textAlign = TextAlign.Center,
                color = Color.Black.copy(alpha = 0.5f),
                fontSize = 16.sp
            )


            TextFieldLoneWorker(
                input = timer,
                onInputChange = { newValue ->
                    timer = newValue
                },
                label = null,
                placeholder = stringResource(R.string.enter_time_in_mins),
                leadingIcon = Icons.Outlined.AccessTime,
                keyboardType = KeyboardType.Number,
                topPadding = CUSTOM_MARGIN
            )


            TextFieldLoneWorker(
                input = username,
                onInputChange = { newValue ->
                    username = newValue
                },
                label = null,
                placeholder = stringResource(R.string.your_name),
                leadingIcon = Icons.Filled.Person,
                keyboardType = KeyboardType.Text,
                topPadding = SMALL_MARGIN
            )

            TextFieldLoneWorker(
                input = location,
                onInputChange = { newValue ->
                    location = newValue
                },
                label = null,
                placeholder = stringResource(R.string.your_location),
                leadingIcon = Icons.Filled.LocationOn,
                keyboardType = KeyboardType.Text,
                topPadding = SMALL_MARGIN
            )


            Spacer(modifier = Modifier.height(VERY_SMALL_MARGIN))


            CustomButtonLoneWorker(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        top = MEDIUM_MARGIN,
                        start = MEDIUM_MARGIN,
                        end = MEDIUM_MARGIN
                    ),
                label = stringResource(R.string.rescue_team),
                onButtonClicked = {
                    navController.navigate(Screen.TEAM_SCREEN.route)
                },
                postfixButtonIcon = Icons.AutoMirrored.Filled.ArrowForwardIos,
                prefixButtonIcon = Icons.Filled.People,
                textColor = DarkBlue,
                containerColor = LightBlue
            )
        }
    }
}