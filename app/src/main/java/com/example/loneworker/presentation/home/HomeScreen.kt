package com.example.loneworker.presentation.home

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.loneworker.R
import com.example.loneworker.presentation.navigation.Screen
import com.example.loneworker.ui.theme.CUSTOM_MARGIN
import com.example.loneworker.ui.theme.DarkBlue
import com.example.loneworker.ui.theme.LightBlue
import com.example.loneworker.ui.theme.MEDIUM_MARGIN
import com.example.loneworker.ui.theme.SMALL_MARGIN
import com.example.loneworker.ui.theme.VERY_SMALL_MARGIN
import com.example.loneworker.util.AuthField
import com.example.loneworker.util.CustomButtonLoneWorker
import com.example.loneworker.util.ErrorNames
import com.example.loneworker.util.SnackBar
import com.example.loneworker.util.TextFieldLoneWorker
import com.example.loneworker.util.UiEffect
import com.example.loneworker.util.decodeMessage


@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    navController: NavHostController
) {
    val context = LocalContext.current
    val uiState = viewModel.uiState.collectAsState().value
    val snackbarHostState = remember { SnackbarHostState() }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            navController.navigate(Screen.TIMER_SCREEN.route)
        } else {
            viewModel.onIntent(
                HomeIntent.DisplayError(ErrorNames.PERMISSION_DENIED.value)
            )
        }
    }


    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is UiEffect.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(
                        message = decodeMessage(effect.message, context),
                        actionLabel = effect.actionLabel,
                        duration = SnackbarDuration.Short
                    )
                }

                is UiEffect.Navigate -> {
                    if (effect.route == Screen.TIMER_SCREEN.route) {
                        permissionLauncher.launch(Manifest.permission.SEND_SMS)
                    } else {
                        navController.navigate(effect.route)
                    }
                }

                else -> Unit
            }
        }
    }


    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    viewModel.onIntent(
                        HomeIntent.StartTimer
                    )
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


        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .wrapContentSize()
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
                    input = uiState.timer,
                    onInputChange = { timer ->
                        if (timer.length > 3) {4
                            viewModel.onIntent(
                                HomeIntent.DisplayError(ErrorNames.THREE_DIGITS_ONLY.value)
                            )
                        } else {
                            viewModel.onIntent(
                                HomeIntent.UpdateTextField(AuthField.TIMER, timer)
                            )
                        }
                    },
                    label = null,
                    placeholder = stringResource(R.string.enter_time_in_mins),
                    leadingIcon = Icons.Outlined.AccessTime,
                    keyboardType = KeyboardType.Number,
                    topPadding = CUSTOM_MARGIN
                )


                TextFieldLoneWorker(
                    input = uiState.name,
                    onInputChange = { name ->
                        viewModel.onIntent(
                            HomeIntent.UpdateTextField(AuthField.NAME, name)
                        )
                    },
                    label = null,
                    placeholder = stringResource(R.string.your_name),
                    leadingIcon = Icons.Filled.Person,
                    keyboardType = KeyboardType.Text,
                    topPadding = SMALL_MARGIN
                )

                TextFieldLoneWorker(
                    input = uiState.location,
                    onInputChange = { location ->
                        viewModel.onIntent(
                            HomeIntent.UpdateTextField(AuthField.LOCATION, location)
                        )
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
                        viewModel.onIntent(
                            HomeIntent.RescueTeam
                        )
                    },
                    postfixButtonIcon = Icons.AutoMirrored.Filled.ArrowForwardIos,
                    prefixButtonIcon = Icons.Filled.People,
                    textColor = DarkBlue,
                    containerColor = LightBlue
                )
            }

            SnackBar(
                hostState = snackbarHostState,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 60.dp)
            )
        }
    }
}

