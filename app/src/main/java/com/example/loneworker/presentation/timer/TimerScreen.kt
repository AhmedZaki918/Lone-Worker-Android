package com.example.loneworker.presentation.timer

import android.telephony.SmsManager
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.outlined.Alarm
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavHostController
import com.example.loneworker.R
import com.example.loneworker.ui.theme.BIG_MARGIN
import com.example.loneworker.ui.theme.Blue001
import com.example.loneworker.ui.theme.Blue002
import com.example.loneworker.ui.theme.CUSTOM_MARGIN
import com.example.loneworker.ui.theme.DarkBlue
import com.example.loneworker.ui.theme.EXTRA_LARGE_MARGIN
import com.example.loneworker.ui.theme.Green001
import com.example.loneworker.ui.theme.MEDIUM_MARGIN
import com.example.loneworker.ui.theme.Red001
import com.example.loneworker.ui.theme.SMALL_MARGIN
import com.example.loneworker.util.ButtonLoneWorker
import com.example.loneworker.util.MotionDetector
import com.example.loneworker.util.formatTimer
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun TimerScreen(navController: NavHostController) {

    val context = LocalContext.current

    var isMoving by remember {
        mutableStateOf(false)
    }

    val detector = remember {
        MotionDetector(context) { detected ->
            isMoving = detected
        }
    }

    DisposableEffect(detector) {
        detector.start()
        onDispose {
            detector.stop()
        }
    }


    Column(
        modifier = Modifier.fillMaxSize(),
    ) {
        TimerHeader()
        Timer(isMoving)
        TimerFooter()
    }
}


@Composable
fun TimerFooter() {
    ButtonLoneWorker(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                top = CUSTOM_MARGIN,
                start = BIG_MARGIN,
                end = BIG_MARGIN
            ),
        label = stringResource(R.string.reset),
        onButtonClicked = {

        },
        buttonIcon = Icons.Filled.RestartAlt,
        buttonIconTent = Color.White,
        textColor = Color.White,
        containerColor = Green001,
        buttonHeight = 65.dp,
        textFontSize = 22.sp,
        contentPadding = Arrangement.Center
    )

    Spacer(modifier = Modifier.height(SMALL_MARGIN))

    ButtonLoneWorker(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                top = SMALL_MARGIN,
                start = BIG_MARGIN,
                end = BIG_MARGIN
            ),
        label = stringResource(R.string.stop),
        onButtonClicked = {

        },
        buttonIcon = Icons.Filled.Stop,
        buttonIconTent = Color.White,
        textColor = Color.White,
        containerColor = Red001,
        buttonHeight = 65.dp,
        textFontSize = 22.sp,
        contentPadding = Arrangement.Center
    )

}

@Composable
fun TimerHeader() {
    Column(modifier = Modifier.wrapContentSize()) {

        Image(
            painter = painterResource(id = R.drawable.lone_badge),
            contentDescription = "My Image",
            modifier = Modifier
                .padding(top = EXTRA_LARGE_MARGIN)
                .fillMaxWidth()
                .wrapContentWidth(Alignment.CenterHorizontally)
                .size(130.dp),
        )


        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = SMALL_MARGIN),
            textAlign = TextAlign.Center,
            text = stringResource(R.string.lone_worker),
            color = DarkBlue,
            fontWeight = FontWeight.Bold,
            fontSize = 25.sp
        )

        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = SMALL_MARGIN),
            textAlign = TextAlign.Center,
            text = stringResource(R.string.work_safe),
            color = Color.Gray,
            fontSize = 18.sp
        )
        Spacer(modifier = Modifier.height(MEDIUM_MARGIN))
    }
}


@Composable
fun Timer(isMoving: Boolean) {
    val minutes = 1
    var seconds by remember { mutableIntStateOf(  minutes * 60) }
    val context = LocalContext.current

    LaunchedEffect(isMoving) {
        if (isMoving) {
            // Worker started moving: Reset timer
            seconds = minutes * 60
        } else {
            // Worker stopped moving: Start countdown
            while (seconds > 0) {
                delay(1000L.milliseconds)
                seconds--
            }
        }
    }

        if (seconds == 0){
        val smsManager = context.getSystemService(SmsManager::class.java)
        val message = "Emergency! I need help. Please contact me immediately."


                smsManager.sendTextMessage(
                    "01111574448",
                    null,
                    message,
                    null,
                    null
                )

                smsManager.sendTextMessage(
                    "01127775789",
                    null,
                    message,
                    null,
                    null
                )
            }





    Card(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentWidth(Alignment.CenterHorizontally)
            .size(250.dp),
        shape = CircleShape,
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {

            ConstraintLayout(
                modifier = Modifier
                    .wrapContentSize()
                    .padding(top = 40.dp)
            ) {
                val (icon, textCounter, textCaption) = createRefs()

                Icon(
                    modifier = Modifier
                        .constrainAs(icon) {
                            top.linkTo(parent.top)
                            start.linkTo(parent.start)
                            end.linkTo(parent.end)
                        }
                        .size(40.dp),
                    imageVector = Icons.Outlined.Alarm,
                    contentDescription = null,
                    tint = DarkBlue
                )

                Text(
                    modifier = Modifier.constrainAs(textCounter) {
                        top.linkTo(icon.bottom, MEDIUM_MARGIN)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    },
                    text = formatTimer(minutes,seconds),
                    fontSize = if (minutes > 60) 45.sp else 60.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkBlue
                )


                Text(
                    modifier = Modifier.constrainAs(textCaption) {
                        top.linkTo(textCounter.bottom, SMALL_MARGIN)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    },
                    text = if (minutes > 60) stringResource(R.string.hours)
                    else if (seconds > 60) stringResource(R.string.minutes)
                    else stringResource(R.string.seconds),
                    fontSize = 18.sp,
                    color = Color.Gray
                )
            }


            CircularProgressIndicator(
                progress = {
                    seconds / (minutes * 60f)
                },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                strokeWidth = 16.dp,
                color = Blue001,
                trackColor = Blue002
            )
        }
    }
}
