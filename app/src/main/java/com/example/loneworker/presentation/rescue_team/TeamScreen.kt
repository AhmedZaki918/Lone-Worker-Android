package com.example.loneworker.presentation.rescue_team

import android.app.Activity
import android.provider.ContactsContract
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.navigation.NavHostController
import com.example.loneworker.R
import com.example.loneworker.ui.theme.CUSTOM_MARGIN
import com.example.loneworker.ui.theme.DarkBlue
import com.example.loneworker.ui.theme.DarkBlue003
import com.example.loneworker.ui.theme.LARGE_MARGIN
import com.example.loneworker.ui.theme.LightBlue
import com.example.loneworker.ui.theme.MEDIUM_MARGIN
import com.example.loneworker.ui.theme.SMALL_MARGIN
import com.example.loneworker.ui.theme.TINY_MARGIN
import com.example.loneworker.util.ButtonLoneWorker
import com.example.loneworker.util.TextFieldLoneWorker
import com.example.loneworker.util.phoneIntent

@Composable
fun TeamScreen(navController: NavHostController) {


    var firstName by remember {
        mutableStateOf("")
    }

    var secondName by remember {
        mutableStateOf("")
    }

    var thirdName by remember {
        mutableStateOf("")
    }


    var firstPhone by remember {
        mutableStateOf("")
    }

    var secondPhone by remember {
        mutableStateOf("")
    }

    var thirdPhone by remember {
        mutableStateOf("")
    }

    val context = LocalContext.current
    var selectedMember by remember { mutableIntStateOf(0) }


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

                    when (selectedMember) {
                        1 -> {
                            firstName = name
                            firstPhone = phone
                        }

                        2 -> {
                            secondName = name
                            secondPhone = phone
                        }

                        3 -> {
                            thirdName = name
                            thirdPhone = phone
                        }
                    }
                }
            }
        }
    }


    Scaffold { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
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
                color = androidx.compose.ui.graphics.Color.Black.copy(alpha = 0.5f),
                fontSize = 16.sp
            )


            // 1st Rescue member
            MemberCard(
                placeholder = "1st",
                nameInput = firstName,
                nameInputChanged = { value ->
                    firstName = value
                },
                phoneInput = firstPhone,
                phoneInputChanged = { value ->
                    firstPhone = value
                },
                onButtonClicked = {
                    selectedMember = 1
                    contactPicker.launch(phoneIntent())
                }
            )

            // 2nd Rescue member
            MemberCard(
                placeholder = "2nd",
                nameInput = secondName,
                nameInputChanged = { value ->
                    secondName = value
                },
                phoneInput = secondPhone,
                phoneInputChanged = { value ->
                    secondPhone = value
                },
                onButtonClicked = {
                    selectedMember = 2
                    contactPicker.launch(phoneIntent())
                }
            )

            // 3rd Rescue member
            MemberCard(
                placeholder = "3rd",
                nameInput = thirdName,
                nameInputChanged = { value ->
                    thirdName = value
                },
                phoneInput = thirdPhone,
                phoneInputChanged = { value ->
                    thirdPhone = value
                },
                onButtonClicked = {
                    selectedMember = 3
                    contactPicker.launch(phoneIntent())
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
            modifier = Modifier.fillMaxWidth(0.8f),
            input = nameInput,
            onInputChange = { newValue ->
                nameInputChanged(newValue)
            },
            label = null,
            placeholder = "$placeholder Rescue member",
            leadingIcon = Icons.Filled.Person,
            keyboardType = KeyboardType.Text,
            topPadding = MEDIUM_MARGIN,
            endPadding = TINY_MARGIN
        )

        FloatingActionButton(
            onClick = {
                onButtonClicked()
            },
            modifier = Modifier
                .size(56.dp)
                .padding(top = CUSTOM_MARGIN),
            shape = RoundedCornerShape(12.dp),
            containerColor = LightBlue,
            contentColor = DarkBlue,
            elevation = FloatingActionButtonDefaults.elevation(
                defaultElevation = 0.dp,
                pressedElevation = 0.dp,
                focusedElevation = 0.dp,
                hoveredElevation = 0.dp
            )
        ) {
            Icon(
                imageVector = Icons.Filled.PersonAdd,
                contentDescription = ""
            )
        }
    }

    TextFieldLoneWorker(
        modifier = Modifier.fillMaxWidth(0.8f),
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

