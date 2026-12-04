package com.example.drivematch.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.drivematch.data.sampleCar1
import com.example.drivematch.model.Rental
import com.example.drivematch.model.RentalItem
import com.example.drivematch.R
import com.example.drivematch.component.formatRentalDate

@Composable
fun RentalDetailsDialog(
    rentalItem: RentalItem,
    onDismiss: () -> Unit,
    onCancelRental: () -> Unit
) {
    var showConfirm by remember { mutableStateOf(false) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                CarDetailsContent(car = rentalItem.car)
                Spacer(Modifier.height(24.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = stringResource(R.string.rental_description),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text(

                        text = stringResource(R.string.rental_hours_value, rentalItem.rental.hours),
                        style = MaterialTheme.typography.titleMedium,
                    )
                }

                Spacer(Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = stringResource(R.string.rental_date),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text(
                        text = formatRentalDate(rentalItem.rental.startedAtMillis),
                        style = MaterialTheme.typography.titleMedium,
                    )
                }

                Spacer(Modifier.height(16.dp))
                OutlinedButton(
                    onClick = { showConfirm = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(R.string.rental_cancellation_text), style = MaterialTheme.typography.headlineSmall)
                }
                if (showConfirm) {
                    AlertDialog(
                        onDismissRequest = { showConfirm = false },
                        title = { Text(stringResource(R.string.rental_cancellation)) },
                        text = { Text(stringResource(R.string.rental_cancellation_desc)) },
                        confirmButton = {
                            TextButton(onClick = {
                                showConfirm = false
                                onCancelRental()
                            }) { Text(stringResource(R.string.rental_cancellation_text)) }
                        },
                        dismissButton = {
                            TextButton(onClick = { showConfirm = false }) { Text(stringResource(R.string.back)) }
                        }
                    )
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true, name = "Диалоговое окно аренды RU", widthDp = 360, heightDp = 750, locale = "ru")
fun RentalDetailsDialogPreview() {
    MaterialTheme {
        RentalDetailsDialog(
            rentalItem = RentalItem(
                car = sampleCar1,
                rental = Rental(
                    id = 1,
                    carId = sampleCar1.id,
                    hours = 24,
                    totalPrice = sampleCar1.priceFor(24),
                    startedAtMillis = 1_700_000_000_000L
                )
            ),
            onDismiss = {},
            onCancelRental = {}
        )
    }
}