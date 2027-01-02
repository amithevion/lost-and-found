package com.colman.lostandfound.form

import com.colman.lostandfound.model.Item
import java.io.Serializable

/** What the user typed so far. Serializable, like [FormErrors], so rememberSaveable can keep it. */
data class ItemForm(
    val id: String = "",
    val title: String = "",
    val phone: String = "",
    val location: String = "",
    val returned: Boolean = false,
) : Serializable

enum class FieldError { Required, IdTaken, InvalidPhone }

data class FormErrors(
    val id: FieldError? = null,
    val title: FieldError? = null,
    val phone: FieldError? = null,
    val location: FieldError? = null,
) : Serializable

/** The errors without those of the fields that the user changed: they are checked again on Save. */
fun FormErrors.afterChange(old: ItemForm, new: ItemForm) = FormErrors(
    id = if (new.id == old.id) id else null,
    title = if (new.title == old.title) title else null,
    phone = if (new.phone == old.phone) phone else null,
    location = if (new.location == old.location) location else null,
)

sealed interface FormResult {
    data class Valid(val item: Item) : FormResult
    data class Invalid(val errors: FormErrors) : FormResult
}

fun Item.toForm() = ItemForm(id, title, phone, location, returned)

fun ItemForm.validate(isIdTaken: (String) -> Boolean): FormResult {
    val item = Item(id.trim(), title.trim(), phone.trim(), location.trim(), returned)
    val errors = FormErrors(
        id = when {
            item.id.isEmpty() -> FieldError.Required
            isIdTaken(item.id) -> FieldError.IdTaken
            else -> null
        },
        title = if (item.title.isEmpty()) FieldError.Required else null,
        phone = when {
            item.phone.isEmpty() -> FieldError.Required
            !isPhone(item.phone) -> FieldError.InvalidPhone
            else -> null
        },
        location = if (item.location.isEmpty()) FieldError.Required else null,
    )
    return if (errors == FormErrors()) FormResult.Valid(item) else FormResult.Invalid(errors)
}

/** Digits, spaces and dashes, with an optional + at the start, and 9 to 15 digits. */
private fun isPhone(text: String): Boolean {
    val rest = text.removePrefix("+")
    return rest.all { it in '0'..'9' || it == ' ' || it == '-' } &&
        rest.count { it in '0'..'9' } in 9..15
}
