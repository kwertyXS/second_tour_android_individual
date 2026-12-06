package ru.nto.guestmanagement.mobile.task.a1
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import ru.nto.guestmanagement.mobile.model.PassDetails
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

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
    Column() {
        Text(modifier = Modifier.testTag("pass_holder"), text = "sdfsd")

        if (organisation != null &&
            organisation.replace(" ", "") != "")
            Text(modifier = Modifier.testTag("pass_organization"), text = organisation)

        Text(modifier = Modifier.testTag("pass_valid_period"), text = textValid(validFrom, validTo))

        Text(modifier = Modifier.testTag("pass_entries_limit"), text = textLimit(limit))
    }
}



fun textValid(validFrom : LocalDateTime, validTo : LocalDateTime) : String{
    val format = DateTimeFormatter.ofPattern("dd.MM.yyyy")
    val gap = validFrom.until(validTo, ChronoUnit.DAYS)
    if (gap < 1)
        return "Действует ${validFrom.format(format)}, 09:00–18:00"
    return "Действует с ${validFrom.format(format)} 09:00 по ${validTo.format(format)} 18:00"
}



fun textLimit(total_limit : Int) : String{
    if (total_limit == 1)
        return "Разовый пропуск"
    val text : String = "Лимит: $total_limit ";
    if (total_limit % 10 == 1 && total_limit != 11)
        return text + "проход"
    if (total_limit % 10 in 2..4 && total_limit !in 12..14)
        return text + "прохода"
    return text + "проходов"

}