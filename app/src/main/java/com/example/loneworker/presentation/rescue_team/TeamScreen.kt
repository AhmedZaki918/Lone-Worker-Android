package com.example.loneworker.presentation.rescue_team

import android.app.Activity
import android.provider.ContactsContract
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Phone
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.loneworker.R
import com.example.loneworker.data.local.Constants.HIGH_PRIORITY
import com.example.loneworker.data.local.Constants.LOW_PRIORITY
import com.example.loneworker.data.local.Constants.MEDIUM_PRIORITY
import com.example.loneworker.ui.theme.CUSTOM_MARGIN
import com.example.loneworker.ui.theme.DarkBlue
import com.example.loneworker.ui.theme.DarkBlue003
import com.example.loneworker.ui.theme.LARGE_MARGIN
import com.example.loneworker.ui.theme.MEDIUM_MARGIN
import com.example.loneworker.ui.theme.SMALL_MARGIN
import com.example.loneworker.ui.theme.TINY_MARGIN
import com.example.loneworker.util.ButtonLoneWorker
import com.example.loneworker.util.SnackBar
import com.example.loneworker.util.TextFieldLoneWorker
import com.example.loneworker.util.UiEffect
import com.example.loneworker.util.decodeMessage
import com.example.loneworker.util.phoneIntent

@Composable
fun TeamScreen(
    viewModel: TeamViewModel = hiltViewModel(),
    navController: NavHostController
) {
    val context = LocalContext.current
    val uiState = viewModel.uiState.collectAsState().value
    val snackbarHostState = remember { SnackbarHostState() }

    val contactPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->

        if (result.resultCode == Activity.RESULT_OK) {
            val uri = result.data?.data ?: return@rememberLauncherForActivityResult

            context.contentResolver.query(
                uri,
                arrayOf(
                    ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
                    ContactsContract.CommonDataKinds.Phone.NUMBER
                ),
                null,
                null,
                null
            )?.use { cursor ->

                if (cursor.moveToFirst()) {
                    val name = cursor.getString(0)
                    val phone = cursor.getString(1)

                    when (uiState.priority) {
                        HIGH_PRIORITY -> {
                            viewModel.onIntent(
                                TeamIntent.UpdateTextField(
                                    username = name,
                                    phoneNumber = phone,
                                    priority = HIGH_PRIORITY
                                )
                            )
                        }

                        MEDIUM_PRIORITY -> {
                            viewModel.onIntent(
                                TeamIntent.UpdateTextField(
                                    username = name,
                                    phoneNumber = phone,
                                    priority = MEDIUM_PRIORITY
                                )
                            )
                        }

                        LOW_PRIORITY -> {
                            viewModel.onIntent(
                                TeamIntent.UpdateTextField(
                                    username = name,
                                    phoneNumber = phone,
                                    priority = LOW_PRIORITY
                                )
                            )
                        }
                    }
                }
            }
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

                is UiEffect.ImplementPermission -> {
                    contactPicker.launch(phoneIntent())
                }

                is UiEffect.PobBackStack -> {
                    navController.popBackStack()
                }

                else -> Unit
            }
        }
    }


    Scaffold { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .imePadding()
                    .verticalScroll(rememberScrollState())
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
                            .height(150.dp),
                        contentScale = ContentScale.Crop
                    )
                }

                Text(
                    modifier = Modifier
                        .padding(top = CUSTOM_MARGIN)
                        .fillMaxWidth(),
                    text = "Rescue Team",
                    textAlign = TextAlign.Center,
                    color = DarkBlue,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    modifier = Modifier
                        .padding(top = SMALL_MARGIN)
                        .fillMaxWidth(),
                    text = "Please fill in the required details",
                    textAlign = TextAlign.Center,
                    color = Color.Black.copy(alpha = 0.5f),
                    fontSize = 16.sp
                )


                // 1st Rescue member
                MemberCard(
                    placeholder = "1st",
                    nameInput = uiState.rescueTeam.firstRescuer,
                    nameInputChanged = { value ->
                        viewModel.onIntent(
                            TeamIntent.UpdateTextField(
                                username = value,
                                phoneNumber = uiState.rescueTeam.firstPhoneNumber,
                                priority = HIGH_PRIORITY
                            )
                        )
                    },
                    phoneInput = uiState.rescueTeam.firstPhoneNumber,
                    phoneInputChanged = { value ->
                        viewModel.onIntent(
                            TeamIntent.UpdateTextField(
                                phoneNumber = value,
                                username = uiState.rescueTeam.firstRescuer,
                                priority = HIGH_PRIORITY
                            )
                        )
                    },
                    onButtonClicked = {
                        viewModel.onIntent(TeamIntent.ImportContact(HIGH_PRIORITY))
                    }
                )

                // 2nd Rescue member
                MemberCard(
                    placeholder = "2nd",
                    nameInput = uiState.rescueTeam.secondRescuer,
                    nameInputChanged = { value ->
                        viewModel.onIntent(
                            TeamIntent.UpdateTextField(
                                username = value,
                                phoneNumber = uiState.rescueTeam.secondPhoneNumber,
                                priority = MEDIUM_PRIORITY
                            )
                        )
                    },
                    phoneInput = uiState.rescueTeam.secondPhoneNumber,
                    phoneInputChanged = { value ->
                        viewModel.onIntent(
                            TeamIntent.UpdateTextField(
                                username = uiState.rescueTeam.secondRescuer,
                                phoneNumber = value,
                                priority = MEDIUM_PRIORITY
                            )
                        )
                    },
                    onButtonClicked = {
                        viewModel.onIntent(TeamIntent.ImportContact(MEDIUM_PRIORITY))
                    }
                )

                // 3rd Rescue member
                MemberCard(
                    placeholder = "3rd",
                    nameInput = uiState.rescueTeam.thirdRescuer,
                    nameInputChanged = { value ->
                        viewModel.onIntent(
                            TeamIntent.UpdateTextField(
                                phoneNumber = uiState.rescueTeam.thirdPhoneNumber,
                                username = value,
                                priority = LOW_PRIORITY
                            )
                        )
                    },
                    phoneInput = uiState.rescueTeam.thirdPhoneNumber,
                    phoneInputChanged = { value ->
                        viewModel.onIntent(
                            TeamIntent.UpdateTextField(
                                username = uiState.rescueTeam.thirdRescuer,
                                phoneNumber = value,
                                priority = LOW_PRIORITY
                            )
                        )
                    },
                    onButtonClicked = {
                        viewModel.onIntent(TeamIntent.ImportContact(LOW_PRIORITY))
                    }
                )



                    ButtonLoneWorker(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                top = LARGE_MARGIN,
                                start = LARGE_MARGIN,
                                end = LARGE_MARGIN
                            ),
                        label = "Save",
                        onButtonClicked = {
                            viewModel.onIntent(TeamIntent.Save)
                        },
                        buttonIcon = Icons.Filled.Check,
                        buttonIconTent = Color.White,
                        textColor = Color.White,
                        containerColor = DarkBlue003,
                        buttonHeight = 50.dp,
                        textFontSize = 20.sp,
                        contentPadding = Arrangement.Center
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


@Composable
fun MemberCard(
    placeholder: String,
    nameInput: String,
    nameInputChanged: (String) -> Unit,
    phoneInput: String,
    phoneInputChanged: (String) -> Unit,
    onButtonClicked: () -> Unit,
) {
    Row(modifier = Modifier.fillMaxWidth()) {
        TextFieldLoneWorker(
            modifier = Modifier.fillMaxWidth(),
            input = nameInput,
            onInputChange = { newValue ->
                nameInputChanged(newValue)
            },
            label = null,
            placeholder = "$placeholder Rescue member",
            leadingIcon = Icons.Filled.Person,
            keyboardType = KeyboardType.Text,
            topPadding = MEDIUM_MARGIN,
            endPadding = TINY_MARGIN,
            trailingIcon = {
                Icon(
                    modifier = Modifier.clickable {
                        onButtonClicked()
                    },
                    imageVector = Icons.Filled.PersonAdd,
                    contentDescription = ""
                )
            }
        )
    }

    TextFieldLoneWorker(
        modifier = Modifier.fillMaxWidth(),
        input = phoneInput,
        onInputChange = { newValue ->
            phoneInputChanged(newValue)
        },
        label = null,
        placeholder = "$placeholder Phone number",
        leadingIcon = Icons.Filled.Phone,
        keyboardType = KeyboardType.Phone,
        topPadding = SMALL_MARGIN,
    )
}

