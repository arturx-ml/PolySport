package ai.polyapps.polysport.presentation

import ai.polyapps.polysport.data.repository.MarketRepository
import ai.polyapps.polysport.domain.model.Market
import ai.polyapps.polysport.util.Logger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MarketsUiState(
    val markets: List<Market> = emptyList(),
    val topMovers: List<Market> = emptyList(),
    val filteredMarkets: List<Market> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val selectedFilter: String = "All"
)

class MarketsViewModel(
    private val repository: MarketRepository,
    private val scope: CoroutineScope = CoroutineScope(Dispatchers.Main)
) {
    private val _uiState = MutableStateFlow(MarketsUiState())
    val uiState: StateFlow<MarketsUiState> = _uiState.asStateFlow()
    
    init {
        Logger.d("MarketsViewModel: Initializing")
        loadMarkets()
    }
    
    fun loadMarkets(forceRefresh: Boolean = false) {
        Logger.d("MarketsViewModel: loadMarkets called (forceRefresh=$forceRefresh)")
        scope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            repository.getMarkets(forceRefresh).collect { result ->
                result.fold(
                    onSuccess = { markets ->
                        Logger.d("MarketsViewModel: Received ${markets.size} markets")
                        if (markets.isNotEmpty()) {
                            Logger.d("MarketsViewModel: First market: ${markets.first().title.take(50)}")
                        }
                        _uiState.value = _uiState.value.copy(
                            markets = markets,
                            filteredMarkets = applyFilters(markets, _uiState.value.searchQuery, _uiState.value.selectedFilter),
                            topMovers = markets.take(5),
                            isLoading = false,
                            error = null
                        )
                    },
                    onFailure = { error ->
                        Logger.e("MarketsViewModel: Error - ${error.message}", error)
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = error.message ?: "Unknown error"
                        )
                    }
                )
            }
        }
    }
    
    fun onSearchQueryChange(query: String) {
        _uiState.value = _uiState.value.copy(
            searchQuery = query,
            filteredMarkets = applyFilters(_uiState.value.markets, query, _uiState.value.selectedFilter)
        )
    }
    
    fun onFilterChange(filter: String) {
        _uiState.value = _uiState.value.copy(
            selectedFilter = filter,
            filteredMarkets = applyFilters(_uiState.value.markets, _uiState.value.searchQuery, filter)
        )
    }
    
    fun getMarketById(id: String): Market? {
        return _uiState.value.markets.find { it.id == id }
    }
    
    private fun applyFilters(markets: List<Market>, query: String, filter: String): List<Market> {
        return markets.filter { market ->
            val matchesQuery = query.isEmpty() || 
                market.title.contains(query, ignoreCase = true) ||
                market.sport.contains(query, ignoreCase = true)
            
            val matchesFilter = filter == "All" || 
                market.sport.equals(filter, ignoreCase = true)
            
            matchesQuery && matchesFilter
        }
    }
}
