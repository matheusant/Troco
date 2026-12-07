package com.heracles.troco.ui.screen.fiado

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.heracles.troco.R
import com.heracles.troco.components.ButtonComponent
import com.heracles.troco.components.TrocoTextField
import com.heracles.troco.components.formatMoney
import com.heracles.troco.components.roundToNearestFive
import com.heracles.troco.ui.theme.DMSansFontFamily
import com.heracles.troco.ui.theme.RubikFontFamily
import com.heracles.troco.ui.theme.TrocoTheme

@Composable
fun FiadoGetPaidScreen(
    state: FiadoGetPaidUiState,
    onValuePaidChange: (String) -> Unit,
    onObsChange: (String) -> Unit,
    onAddPaidValue: (Long) -> Unit,
) {
    val firstPillValue = (state.amount / 3).roundToNearestFive()
    val secondPillValue = (state.amount / 2).roundToNearestFive()
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            FiadoGetPaidCardBalance(
                balance = state.amount.formatMoney(),
                isPaid = false
            )

            TrocoTextField(
                value = state.valuePaid,
                onValueChange = onValuePaidChange,
                label = "Valor Recebido (R$)",
                placeholder = "Digite o valor",
                isMoney = true,
                leadingIcon = painterResource(R.drawable.ic_money),
                keyboardType = KeyboardType.Decimal,
                keyboardCapitalization = KeyboardCapitalization.Words,
                labelTextStyle = TextStyle(
                    fontFamily = DMSansFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.primary
                ),
                modifier = Modifier.fillMaxWidth(),
            )

            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 85.dp),
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.heightIn(max = 150.dp)
            ) {
                item {
                    FiadoGetPaidPill(
                        text = "Quitar tudo",
                        value = state.amount,
                        payAll = true,
                        onAddValue = onAddPaidValue
                    )
                }
                item {
                    FiadoGetPaidPill(
                        text = firstPillValue.formatMoney(),
                        value = firstPillValue,
                        onAddValue = onAddPaidValue
                    )
                }
                item {
                    FiadoGetPaidPill(
                        text = secondPillValue.formatMoney(),
                        value = secondPillValue,
                        onAddValue = onAddPaidValue
                    )
                }
            }

            TrocoTextField(
                value = state.obs,
                onValueChange = onObsChange,
                label = "Observação (Opcional)",
                placeholder = "Digite a observação",
                leadingIcon = painterResource(R.drawable.ic_obs),
                keyboardType = KeyboardType.Decimal,
                keyboardCapitalization = KeyboardCapitalization.Words,
                labelTextStyle = TextStyle(
                    fontFamily = DMSansFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.primary
                ),
                modifier = Modifier.fillMaxWidth(),
            )

        }

        Column(
            modifier = Modifier
                .padding(vertical = 24.dp)
                .fillMaxWidth()
        ) {
            ButtonComponent(
                content = {
                    Text(
                        text = "Registrar Pagamento",
                        style = TextStyle(
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontStyle = FontStyle.Normal,
                            fontFamily = RubikFontFamily
                        ),
                    )
                },
                onClick = {}
            )
        }
    }
}

@Composable
fun FiadoGetPaidCardBalance(
    balance: String,
    isPaid: Boolean,
) {
    val (backgroundColor, textColor) = when (isPaid) {
        true -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.primary
        false -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.secondary
    }
    Card(
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        ),
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, textColor),
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Saldo devedor total:",
                style = TextStyle(
                    fontFamily = DMSansFontFamily,
                    fontWeight = FontWeight.Normal,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = balance,
                style = TextStyle(
                    fontFamily = RubikFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = textColor
                )
            )
        }
    }
}

@Composable
fun FiadoGetPaidPill(
    text: String,
    value: Long,
    onAddValue: (Long) -> Unit,
    payAll: Boolean = false,
) {
    val (backgroundColor, textColor) = when (payAll) {
        true -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onAddValue(value)
            },
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = text,
            color = textColor,
            modifier = Modifier
                .background(backgroundColor, shape = RoundedCornerShape(8.dp))
                .padding(horizontal = 16.dp, vertical = 8.dp),
            style = TextStyle(
                fontFamily = DMSansFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
                color = textColor
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun FiadoGetPaidScreenPreview() {
    TrocoTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            FiadoGetPaidScreen(
                state = FiadoGetPaidUiState(
                    amount = 500L
                ),
                onValuePaidChange = {},
                onAddPaidValue = {},
                onObsChange = {}
            )
        }
    }
}