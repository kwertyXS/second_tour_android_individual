package ru.nto.guestmanagement.mobile.task.a2
import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.core.content.ContextCompat
import ru.nto.guestmanagement.mobile.R
import ru.nto.guestmanagement.mobile.data.TimeProvider
import ru.nto.guestmanagement.mobile.model.PassData
import ru.nto.guestmanagement.mobile.model.PassStatus
import ru.nto.guestmanagement.mobile.ui.PassQr
import ru.nto.guestmanagement.mobile.ui.statusColor


fun status2Text(status : PassStatus) : String{
    return when (status){
        PassStatus.BLOCKED -> "Заблокирован"
        PassStatus.NOT_STARTED -> "Ещё не действует"
        PassStatus.EXPIRED -> "Истёк"
        PassStatus.EXHAUSTED -> "Лимит проходов исчерпан"
        PassStatus.ACTIVE -> "Активен"
        else -> throw Exception("Ошибка определения типа")
    }
}

fun status2Color(context: Context, status : PassStatus) : Color {
    return when (status){
        PassStatus.BLOCKED -> Color(ContextCompat.getColor(context, R.color.status_blocked))
        PassStatus.NOT_STARTED -> Color(ContextCompat.getColor(context, R.color.status_not_started))
        PassStatus.EXPIRED -> Color(ContextCompat.getColor(context, R.color.status_expired))
        PassStatus.EXHAUSTED -> Color(ContextCompat.getColor(context, R.color.status_exhausted))
        PassStatus.ACTIVE -> Color(ContextCompat.getColor(context, R.color.status_active))
        else -> throw Exception("Ошибка определения цвета")
    }
}


/** A2. Метка статуса и QR-код (или заглушка «QR-код недоступен»). */
@Composable
fun PassAccessPanel(data: PassData, timeProvider: TimeProvider, modifier: Modifier = Modifier) {
    val status = calculatePassStatus(data.pass, data.scans, timeProvider.now())
    val context = LocalContext.current
    Column(modifier = modifier) {
        Text(
            text = status2Text(status),
            modifier = Modifier.testTag("pass_status").statusColor(status2Color(context, status))
        )
        if (status == PassStatus.ACTIVE)
            PassQr(data.pass.qrCode)
        else
            Text(text = "QR-код недоступен", modifier = Modifier.testTag("pass_qr_hidden"))

    }
}
