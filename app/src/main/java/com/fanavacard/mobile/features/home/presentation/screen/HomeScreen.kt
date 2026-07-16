package com.fanavacard.mobile.features.home.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fanavacard.mobile.core.ui.card.component.CardPager
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.home.presentation.contract.HomeContent
import com.fanavacard.mobile.features.home.presentation.contract.HomeEvent
import com.fanavacard.mobile.features.home.presentation.contract.HomeIntent
import com.fanavacard.mobile.features.home.presentation.viewmodel.HomeViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
    onNavigateToAddCard: () -> Unit,
    onShareCard: (CardId) -> Unit,
    onShowCardMenu: (CardId) -> Unit
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.events.collectLatest { event ->
            when (event) {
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

            when (val content = state.content) {

                HomeContent.Loading ->
                    LoadingContent(modifier = Modifier.fillMaxSize())

                HomeContent.Empty ->
                    EmptyContent(
                        modifier = Modifier.fillMaxSize(),
                        onAddCard = { viewModel.onIntent(HomeIntent.AddCardClicked) }
                    )

                is HomeContent.Error ->
                    ErrorContent(
                        modifier = Modifier.fillMaxSize(),
                        message = content.message,
                        onRetry = { viewModel.onIntent(HomeIntent.Retry) }
                    )

                is HomeContent.Data ->
                    CardPager(
                        modifier = Modifier.fillMaxSize(),
                        pages = content.pages,
                        selectedPage = content.selectedIndex,
                        onPageChanged = { viewModel.onIntent(HomeIntent.PageChanged(it)) },
                        onCardClick = { /* reserved for card detail navigation */ },
                        onShareClick = { viewModel.onIntent(HomeIntent.ShareCard(it)) },
                        onMoreClick = { viewModel.onIntent(HomeIntent.MoreClicked(it)) },
                        onShowBalance = { viewModel.onIntent(HomeIntent.ToggleBalance(it)) },
                        onAddCard = { viewModel.onIntent(HomeIntent.AddCardClicked) }
                    )
            }
        }
    }
}

@Composable
private fun LoadingContent(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
private fun EmptyContent(onAddCard: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "No cards yet", style = MaterialTheme.typography.titleMedium)
        Text(
            text = "Add your first bank card to get started",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Button(onClick = onAddCard, modifier = Modifier.padding(top = 16.dp)) {
            Icon(imageVector = Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
            Text(text = "Add Card", modifier = Modifier.padding(start = 8.dp))
        }
    }
}

@Composable
private fun ErrorContent(message: String, onRetry: () -> Unit, modifier: Modifier = Modifier) {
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
