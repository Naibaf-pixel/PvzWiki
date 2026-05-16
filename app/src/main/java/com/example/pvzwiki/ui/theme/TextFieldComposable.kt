package com.example.pvzwiki.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.pvzwiki.ui.theme.colorBotonClaro
import com.example.pvzwiki.ui.theme.colorBotonOscuro
import com.example.pvzwiki.ui.theme.colorSombraText
import com.example.pvzwiki.ui.theme.colorTextField

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    isPassword: Boolean = false
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label, color = colorBotonClaro) }, // label en verde claro
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = colorBotonClaro
            )
        },
        visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = if (isPassword) KeyboardOptions(keyboardType = KeyboardType.Password) else KeyboardOptions.Default,
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .background(color = colorTextField, shape = RoundedCornerShape(12.dp)),
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            focusedContainerColor = colorTextField,
            unfocusedContainerColor = colorTextField,
            cursorColor = colorBotonClaro,
            focusedLabelColor = colorSombraText,
            unfocusedLabelColor = colorSombraText, // etiqueta no enfocada más suave con colorSombraText
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        ),
        textStyle = TextStyle(color = Color.White)
    )
}

