package com.fanavacard.mobile.core.bank.presentation.component

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.tooling.preview.Preview
import com.fanavacard.mobile.core.bank.presentation.images.brands.fanAvaCard.fanAvaCardSquare
import com.fanavacard.mobile.core.ui.theme.MobileFanavacardTheme

@Composable
fun FanavaLogo(

    modifier: Modifier = Modifier

) {

    val scheme = MaterialTheme.colorScheme

    val vector = remember(scheme) {

        fanAvaCardSquare(

            primary = scheme.primary,

            secondary = scheme.secondary

        )

    }

    Image(

        modifier = modifier,

        painter = rememberVectorPainter(vector),

        contentDescription = null

    )

}

@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun FanavaLogoPreview() {
    MobileFanavacardTheme(dynamicColor = false) {
        FanavaLogo()
    }
}
