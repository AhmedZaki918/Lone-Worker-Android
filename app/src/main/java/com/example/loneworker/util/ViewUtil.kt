package com.example.loneworker.util

import android.Manifest
import android.content.Context
import android.content.Intent
import android.provider.ContactsContract
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.core.net.toUri
import com.example.loneworker.R
import com.example.loneworker.data.local.Constants.HOURS_FORMAT
import com.example.loneworker.data.local.Constants.MINUTES_FORMAT
import com.example.loneworker.ui.theme.CUSTOM_MARGIN
import com.example.loneworker.ui.theme.DarkBlue
import com.example.loneworker.ui.theme.LARGE_MARGIN
import com.example.loneworker.ui.theme.LightBlue
import com.example.loneworker.ui.theme.MEDIUM_MARGIN
import com.example.loneworker.ui.theme.Off_White
import com.example.loneworker.ui.theme.SMALL_MARGIN
import com.example.loneworker.ui.theme.VERY_SMALL_MARGIN

@Composable
fun TextFieldLoneWorker(
    modifier: Modifier = Modifier,
    input: String,
    label: @Composable (() -> Unit)? = null,
    onInputChange: (String) -> Unit,
    placeholder: String,
    readOnly: Boolean = false,
    leadingIcon: ImageVector,
    trailingIcon: @Composable (() -> Unit)? = null,
    keyboardType: KeyboardType,
    topPadding: Dp = SMALL_MARGIN,
    endPadding: Dp = CUSTOM_MARGIN
) {
    TextField(
        label = label,
        value = input,
        onValueChange = onInputChange,
        placeholder = { Text(placeholder, fontSize = 14.sp) },
        leadingIcon = {
            Icon(
                imageVector = leadingIcon,
                contentDescription = null,
                tint = DarkBlue
            )
        },
        readOnly = readOnly,
        trailingIcon = trailingIcon,
        shape = RoundedCornerShape(16.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        modifier = modifier
            .fillMaxWidth()
            .padding(start = CUSTOM_MARGIN, end = CUSTOM_MARGIN, top = topPadding)
            .shadow(2.dp, RoundedCornerShape(16.dp)),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType)
    )
}

@Composable
fun ButtonLoneWorker(
    modifier: Modifier,
    label: String,
    isVisible: Boolean = true,
    isButtonClickable: Boolean = true,
    onButtonClicked: () -> Unit,
    textFontSize: TextUnit = 14.sp,
    roundedCornerSize: Dp = LARGE_MARGIN,
    contentPadding: Arrangement.Horizontal = Arrangement.Start,
    buttonIcon: ImageVector,
    buttonIconTent: Color,
    textColor: Color,
    containerColor: Color,
    buttonHeight: Dp = 50.dp
) {
    if (isVisible) {
        Button(
            onClick = {
                if (isButtonClickable) {
                    onButtonClicked()
                }
            },
            shape = RoundedCornerShape(roundedCornerSize),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isButtonClickable) containerColor else containerColor.copy(
                    alpha = 0.7f
                ),
                contentColor = Color.White
            ),
            modifier = modifier.height(buttonHeight)
        ) {


            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = contentPadding
            ) {

                Icon(
                    imageVector = buttonIcon,
                    contentDescription = "",
                    tint = buttonIconTent,
                    modifier = Modifier.size(40.dp)
                )


                if (contentPadding == Arrangement.Start) {
                    Spacer(modifier = Modifier.weight(1f))
                } else {
                    Spacer(modifier = Modifier.width(MEDIUM_MARGIN))
                }

                Text(
                    text = label,
                    fontSize = textFontSize,
                    color = textColor
                )


            }
        }
    }
}

@Composable
fun CustomButtonLoneWorker(
    modifier: Modifier,
    label: String,
    isVisible: Boolean = true,
    isButtonClickable: Boolean = true,
    onButtonClicked: () -> Unit,
    textFontSize: TextUnit = 18.sp,
    roundedCornerSize: Dp = LARGE_MARGIN,
    postfixButtonIcon: ImageVector,
    prefixButtonIcon: ImageVector,
    textColor: Color,
    containerColor: Color,
    buttonHeight: Dp = 60.dp
) {
    if (isVisible) {
        Button(
            onClick = {
                if (isButtonClickable) {
                    onButtonClicked()
                }
            },
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 8.dp,
                pressedElevation = 2.dp,
                disabledElevation = 0.dp
            ),
            shape = RoundedCornerShape(roundedCornerSize),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isButtonClickable) containerColor else containerColor.copy(
                    alpha = 0.7f
                ),
                contentColor = Color.White
            ),
            modifier = modifier
        ) {


            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround

            ) {

                Icon(
                    imageVector = prefixButtonIcon,
                    contentDescription = "",
                    tint = DarkBlue,
                    modifier = Modifier.size(40.dp)
                )

                Text(
                    modifier = Modifier.padding(end = MEDIUM_MARGIN),
                    text = label,
                    fontSize = textFontSize,
                    color = textColor
                )

                Icon(
                    imageVector = postfixButtonIcon,
                    contentDescription = "",
                    tint = DarkBlue,
                    modifier = Modifier.size(25.dp)
                )
            }
        }
    }
}

@Composable
fun SnackBar(
    hostState: SnackbarHostState,
    modifier: Modifier = Modifier,
    containerColor : Color = Off_White
) {
    SnackbarHost(
        hostState = hostState,
        modifier = modifier
            .padding(MEDIUM_MARGIN)
    ) { data ->
        Snackbar(
            containerColor = containerColor,
            contentColor = DarkBlue,
            action = {
                IconButton(onClick = {
                    data.dismiss()
                }) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "",
                        tint = DarkBlue
                    )
                }
            }
        ) {
            // Show task has been completed successfully
            if (data.visuals.actionLabel == ActionLabel.SUCCESS.value) {
                Row(modifier = Modifier.wrapContentWidth()) {
                    CircleWithIcon(
                        modifier =  Modifier
                            .padding(end = SMALL_MARGIN)
                            .wrapContentSize()
                            .background(color = DarkBlue, shape = CircleShape),
                        icon = Icons.Default.Done,
                        iconTint = Color.White
                    )

                    Text(text = data.visuals.message)
                }

            } else {
                // Show task has been failed
                ConstraintLayout(modifier = Modifier.wrapContentSize()) {
                    val (icon, text) = createRefs()

                    Icon(
                        modifier = Modifier
                            .constrainAs(icon) {
                                start.linkTo(parent.start)
                                top.linkTo(parent.top)
                                bottom.linkTo(parent.bottom)
                            }
                            .padding(start = SMALL_MARGIN, end = SMALL_MARGIN),
                        imageVector = Icons.Default.Error,
                        contentDescription = "",
                        tint = DarkBlue
                    )

                    Text(
                        modifier = Modifier.constrainAs(text) {
                            start.linkTo(icon.end)
                            top.linkTo(icon.top)
                            bottom.linkTo(icon.bottom)
                        },
                        text = data.visuals.message
                    )
                }
            }
        }
    }
}

@Composable
fun CircleWithIcon(
    modifier: Modifier,
    icon: ImageVector,
    iconTint: Color,
    iconSize: Dp = 23.dp,
    contentPadding: Dp = VERY_SMALL_MARGIN
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Icon(
            modifier = Modifier
                .size(iconSize)
                .padding(contentPadding),
            imageVector = icon,
            contentDescription = "",
            tint = iconTint
        )
    }
}


fun formatTimer(minutes: Int, seconds: Int): String {
    return if (minutes > 60) {
        HOURS_FORMAT.format(seconds / 3600, (seconds % 3600) / 60, seconds % 60)
    } else {
        MINUTES_FORMAT.format(seconds / 60, seconds % 60)
    }
}


fun phoneIntent(): Intent {
    return Intent(Intent.ACTION_PICK).apply {
        type = ContactsContract.CommonDataKinds.Phone.CONTENT_TYPE
    }
}


fun decodeMessage(
    message: String,
    context: Context
): String {
    context.apply {
        return when (message) {
            ErrorNames.THREE_DIGITS_ONLY.value -> getString(R.string.three_digits_only)
            ErrorNames.PERMISSION_DENIED.value -> getString(R.string.permission_denied)
            ErrorNames.REQUIRED_FIELDS.value -> getString(R.string.required_fields)
            ErrorNames.REQUIRED_INPUT.value -> getString(R.string.required_input)
            else -> message
        }
    }
}

//val permissionLauncher =
//    rememberLauncherForActivityResult(
//        ActivityResultContracts.RequestPermission()
//    ) { isGranted ->
//        // Do nothing here



//    }


// This code triggered when the timer run out.
//    if (seconds == 0){
//        val smsManager = context.getSystemService(SmsManager::class.java)
//        val message = "Emergency! I need help. Please contact me immediately."
//
//
//        when {
//            ContextCompat.checkSelfPermission(
//                context,
//                Manifest.permission.SEND_SMS
//            ) == PackageManager.PERMISSION_GRANTED -> {
//
//                smsManager.sendTextMessage(
//                    "01111574448",
//                    null,
//                    message,
//                    null,
//                    null
//                )
//
//                smsManager.sendTextMessage(
//                    "01127775789",
//                    null,
//                    message,
//                    null,
//                    null
//                )
//            }
//
//            else -> {
//                permissionLauncher.launch(
//                    Manifest.permission.SEND_SMS
//                )
//            }
//        }
//
//    }





//        if (
//            ContextCompat.checkSelfPermission(
//                context,
//                Manifest.permission.CALL_PHONE
//            ) == PackageManager.PERMISSION_GRANTED
//        ) {
//            val intent = Intent(
//                Intent.ACTION_CALL,
//                "tel:01111574448".toUri()
//            )
//
//            context.startActivity(intent)
//        } else {
//            permissionLauncher.launch(
//                Manifest.permission.CALL_PHONE
//            )
//        }