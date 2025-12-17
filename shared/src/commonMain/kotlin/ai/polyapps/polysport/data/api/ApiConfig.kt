package ai.polyapps.polysport.data.api

object ApiConfig {
    // Polymarket Gamma API - Public, no API key required for read-only access
    const val POLYMARKET_BASE_URL = "https://gamma-api.polymarket.com"
    
    // CLOB API - for order book data (also public for reads)
    const val POLYMARKET_CLOB_URL = "https://clob.polymarket.com"
    
    // PolygonScan API - requires API key for blockchain data
    const val POLYGONSCAN_BASE_URL = "https://api.polygonscan.com/api"
    const val POLYGONSCAN_API_KEY = "Z7QM97YVQ5YH9292XGQ91CPMGU72VNIDBH"
}
