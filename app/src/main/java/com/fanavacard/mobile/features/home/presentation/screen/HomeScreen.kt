package com.fanavacard.mobile.features.home.presentation.screen

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fanavacard.mobile.core.ui.util.rememberScreenSize
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.presentation.card.component.CardPager
import com.fanavacard.mobile.features.home.presentation.contract.CardContent
import com.fanavacard.mobile.features.home.presentation.contract.CardIntent
import com.fanavacard.mobile.features.home.presentation.contract.HomeCardState
import com.fanavacard.mobile.features.home.presentation.contract.HomeEvent
import com.fanavacard.mobile.features.home.presentation.contract.HomeIntent
import com.fanavacard.mobile.features.home.presentation.contract.HomeServiceState
import com.fanavacard.mobile.features.home.presentation.contract.ServiceContent
import com.fanavacard.mobile.features.home.presentation.viewmodel.HomeViewModel
import com.fanavacard.mobile.features.service.presentation.component.ServiceUiPager
import kotlinx.coroutines.flow.collectLatest

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
    onBack: () -> Unit,
    onNavigateToKahroba: () -> Unit,
    onNavigateToAddCard: () -> Unit,
    onShareCard: (CardId) -> Unit,
    onShowCardMenu: (CardId) -> Unit
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.events.collectLatest { event ->
            when (event) {

                HomeEvent.Back -> onBack()

                HomeEvent.ShowMoreMenu -> {}

                HomeEvent.NavigateToKahroba -> onNavigateToKahroba()

                HomeEvent.NavigateToAddCard -> onNavigateToAddCard()

                is HomeEvent.ShareCard -> onShareCard(event.id)

                is HomeEvent.ShowCardMenu -> onShowCardMenu(event.id)

                is HomeEvent.ShowMessage -> Unit // wire up a snackbar host when you need one
            }
        }
    }

    Scaffold(modifier = modifier) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            val screen = rememberScreenSize()
            val cardWidth = screen.widthDp / 2.6f
            val edgePadding = (screen.widthDp - cardWidth) / 2

            val context = LocalContext.current

            CardPaging(
                context = context,
                viewModel = viewModel,
                cardState = state.card,
                cardWidth = cardWidth,
                edgePadding = edgePadding
            )

            Spacer(Modifier.padding(100.dp))

            ServicePaging(
                context = context,
                viewModel = viewModel,
                serviceState = state.service,
                cardWidth = cardWidth,
                edgePadding = edgePadding
            )
        }
    }
}

@Composable
private fun CardPaging(
    context: Context,
    viewModel: HomeViewModel,
    cardState: HomeCardState,
    cardWidth: Dp,
    edgePadding: Dp
) {

    when (val content = cardState.content) {

        CardContent.Loading ->
            CardLoadingContent(modifier = Modifier.fillMaxSize())

        is CardContent.Error ->
            CardErrorContent(
                modifier = Modifier.fillMaxSize(),
                message = content.message,
                onRetry = {
                    viewModel.onIntent(HomeIntent.Card(CardIntent.Retry))
                }
            )

        is CardContent.Data ->
            CardPager(
                cardWidth = cardWidth,
                edgePadding = if (content.pages.size == 1) edgePadding else 20.dp,
                modifier = Modifier.fillMaxWidth(),
                pages = content.pages,
                selectedPage = content.selectedIndex,

                onPageChanged = {
                    viewModel.onIntent(HomeIntent.Card(CardIntent.PageChanged(it)))
                },

                onCardClick = {
                    Toast.makeText(context, "Card ${it.value}", Toast.LENGTH_SHORT).show()
                },

                onShareClick = {
                    viewModel.onIntent(HomeIntent.Card(CardIntent.ShareCard(it)))
                },

                onMoreClick = {
                    viewModel.onIntent(HomeIntent.Card(CardIntent.MoreClicked(it)))
                },

                onShowBalance = {
                    viewModel.onIntent(HomeIntent.Card(CardIntent.ToggleBalance(it)))
                },

                onAddCard = {
                    viewModel.onIntent(HomeIntent.Card(CardIntent.AddCardClicked))
                }
            )
    }
}

@Composable
private fun ServicePaging(
    context: Context,
    viewModel: HomeViewModel,
    serviceState: HomeServiceState,
    cardWidth: Dp,
    edgePadding: Dp
) {

    when (val content = serviceState.content) {

        ServiceContent.Loading ->
            ServiceLoadingContent(modifier = Modifier.fillMaxSize())

        is ServiceContent.Error ->
            ServiceErrorContent(
                modifier = Modifier.fillMaxSize(),
                message = content.message,
                onRetry = {
                    viewModel.onIntent(HomeIntent.Card(CardIntent.Retry))
                }
            )

        is ServiceContent.Data ->
            ServiceUiPager(
                modifier = Modifier.fillMaxWidth(),
                cardWidth = cardWidth,
                edgePadding = if (content.pages.size == 1) edgePadding else 20.dp,
                pageSpacing = 30.dp,
                pages = content.pages,

                onCardClick = {
                    Toast.makeText(context, "Service ${it.value}", Toast.LENGTH_SHORT).show()
                },

                onMoreClick = {
                    Toast.makeText(context, "More", Toast.LENGTH_SHORT).show()
                }
            )
    }
}


@Composable
private fun ServiceLoadingContent(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ServiceErrorContent(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Warning,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier.size(40.dp)
        )
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 12.dp)
        )
        TextButton(onClick = onRetry, modifier = Modifier.padding(top = 8.dp)) {
            Text("Retry")
        }
    }
}



@Composable
private fun CardLoadingContent(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
private fun CardErrorContent(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Warning,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier.size(40.dp)
        )
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 12.dp)
        )
        TextButton(onClick = onRetry, modifier = Modifier.padding(top = 8.dp)) {
            Text("Retry")
        }
    }
}
