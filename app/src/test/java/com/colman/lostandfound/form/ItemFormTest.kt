package com.colman.lostandfound.form

import com.colman.lostandfound.model.SampleItems
import org.junit.Assert.assertEquals
import org.junit.Test

class ItemFormTest {
    private val form = SampleItems.backpack.toForm()

    private fun phoneError(phone: String): FieldError? =
        when (val result = form.copy(phone = phone).validate { false }) {
            is FormResult.Valid -> null
            is FormResult.Invalid -> result.errors.phone
        }

    @Test
    fun `a full form gives the item`() {
        assertEquals(FormResult.Valid(SampleItems.backpack), form.validate { false })
    }

    @Test
    fun `spaces around the text are removed`() {
        val spaced = form.copy(id = " LF-1024 ", title = " Black backpack ")
        assertEquals(FormResult.Valid(SampleItems.backpack), spaced.validate { false })
    }

    @Test
    fun `an empty form has an error on every field`() {
        val required = FieldError.Required
        val errors = FormErrors(id = required, title = required, phone = required, location = required)
        assertEquals(FormResult.Invalid(errors), ItemForm(title = "  ").validate { false })
    }

    @Test
    fun `a taken id is found even with spaces around it`() {
        val result = form.copy(id = " LF-1025 ").validate { it == "LF-1025" }
        assertEquals(FormResult.Invalid(FormErrors(id = FieldError.IdTaken)), result)
    }

    @Test
    fun `a changed field loses its error and the others keep theirs`() {
        val errors = FormErrors(phone = FieldError.InvalidPhone, location = FieldError.Required)
        assertEquals(
            FormErrors(location = FieldError.Required),
            errors.afterChange(form, form.copy(phone = "0542312719")),
        )
    }

    @Test
    fun `phone numbers`() {
        assertEquals(null, phoneError("0501234567"))
        assertEquals(null, phoneError("03-555-5555"))
        assertEquals(null, phoneError("+972 54 111 2222"))
        assertEquals(FieldError.InvalidPhone, phoneError("12345"))
        assertEquals(FieldError.InvalidPhone, phoneError("call me 0501234567"))
        assertEquals(FieldError.InvalidPhone, phoneError("050+1234567"))
    }
}
