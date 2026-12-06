package ru.nto.guestmanagement.mobile.task.a1
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import ru.nto.guestmanagement.mobile.model.PassDetails
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * A1. Карточка владельца: ФИО, организация, срок действия, лимит проходов.a
 * Подробности и теги — в README.md и в техническом задании.
 */
@Composable
fun PassHolderCard(pass: PassDetails, modifier: Modifier = Modifier) {
    val fullName : String = pass.visitor.fullName
    val organisation : String? = pass.visitor.organization
    val validFrom : LocalDateTime = pass.validFrom
    val validTo : LocalDateTime = pass.validTo
    val limit : Int = pass.maxEntries
    Column(modifier = modifier) {
        Text(modifier = Modifier.testTag("pass_holder"), text = fullName)

        if (!organisation.isNullOrBlank())
            Text(modifier = Modifier.testTag("pass_organization"), text = organisation)

        Text(modifier = Modifier.testTag("pass_valid_period"), text = textValid(validFrom, validTo))

        Text(modifier = Modifier.testTag("pass_entries_limit"), text = textLimit(limit))
    }
}



private fun textValid(validFrom : LocalDateTime, validTo : LocalDateTime) : String{
    val format = DateTimeFormatter.ofPattern("dd.MM.yyyy")
    val formatTime = DateTimeFormatter.ofPattern("HH:mm")
    if (validFrom.toLocalDate() == validTo.toLocalDate())
        return "Действует ${validFrom.format(format)}, ${validFrom.format(formatTime)}–${validTo.format(formatTime)}"
    return "Действует с ${validFrom.format(format)} ${validFrom.format(formatTime)} по ${validTo.format(format)} ${validTo.format(formatTime)}"
}



private fun textLimit(totalLimit : Int) : String{
    if (totalLimit == 1)
        return "Разовый пропуск"
    val text : String = "Лимит: $totalLimit ";
    if (totalLimit % 10 == 1 && totalLimit % 100 != 11)
        return text + "проход"
    if (totalLimit % 10 in 2..4 && totalLimit % 100 !in 12..14)
        return text + "прохода"
    return text + "проходов"
}