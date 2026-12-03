package com.example.drivematch.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.drivematch.R
import com.example.drivematch.model.ProfileError
import com.example.drivematch.view.messageRes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropDownList(
    categories: List<String>,          // все возможные категории
    selected: Set<String>,             // те, что пришли с сервера / выбраны сейчас
    onToggle: (String) -> Unit,        // нажали на категорию
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    error: ProfileError? = null
) {
    var expanded by remember { mutableStateOf(false) }
    val supporting = error?.let { stringResource(it.messageRes()) }
    val cleanSelected = remember(selected) {
        selected
            .flatMap { it.split(",") }
            .map { it.trim() }
            .filter { it.isNotBlank() }
            .toSet()
    }

    ExposedDropdownMenuBox(
        expanded = expanded && enabled,
        onExpandedChange = { if (enabled) expanded = it },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = cleanSelected.joinToString(", "),
            onValueChange = {},
            readOnly = true,
            enabled = enabled,
            isError = error != null,
            supportingText = supporting?.let { { Text(it) } },
            label = { Text(stringResource(R.string.profile_license_category)) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded && enabled) },
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded && enabled,
            onDismissRequest = { expanded = false }
        ) {
            categories.forEach { category ->
                DropdownMenuItem(
                    text = { Text(category) },
                    leadingIcon = {
                        Checkbox(
                            checked = category in cleanSelected,
                            onCheckedChange = null   // клик обрабатывает сам пункт меню
                        )
                    },
                    onClick = { onToggle(category) } // expanded не трогаем, меню остаётся открытым
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityDropDownList(
    cities: List<String>,
    selectedCity: String,
    onCitySelected: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    error: ProfileError? = null
) {
    var expanded by remember { mutableStateOf(false) }
    val supporting = error?.let { stringResource(it.messageRes()) }

    ExposedDropdownMenuBox(
        expanded = expanded && enabled,
        onExpandedChange = { if (enabled) expanded = it },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = selectedCity,
            onValueChange = {},
            readOnly = true,
            enabled = enabled,
            isError = error != null,
            supportingText = supporting?.let { { Text(it) } },
            label = { Text(stringResource(R.string.profile_city)) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded && enabled) },
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded && enabled,
            onDismissRequest = { expanded = false }
        ) {
            cities.forEach { city ->
                DropdownMenuItem(
                    text = { Text(city) },
                    onClick = {
                        onCitySelected(city)
                        expanded = false
                    }
                )
            }
        }
    }
}