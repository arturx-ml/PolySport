package ai.polyapps.polysport.data.api

import ai.polyapps.polysport.data.api.dto.PolygonScanResponse
import ai.polyapps.polysport.data.api.dto.PolygonScanTransaction
import ai.polyapps.polysport.data.api.dto.PolygonScanTokenTransfer
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*

class PolygonScanApi(private val client: HttpClient) {
    
    suspend fun getBalance(address: String): Result<String> {
        return try {
            val response = client.get(ApiConfig.POLYGONSCAN_BASE_URL) {
                parameter("module", "account")
                parameter("action", "balance")
                parameter("address", address)
                parameter("apikey", ApiConfig.POLYGONSCAN_API_KEY)
            }
            val result = response.body<PolygonScanResponse<String>>()
            if (result.status == "1") {
                Result.success(result.result ?: "0")
            } else {
                Result.failure(Exception(result.message ?: "Unknown error"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getTransactions(
        address: String,
        startBlock: Long = 0,
        endBlock: Long = 99999999,
        page: Int = 1,
        offset: Int = 50,
        sort: String = "desc"
    ): Result<List<PolygonScanTransaction>> {
        return try {
            val response = client.get(ApiConfig.POLYGONSCAN_BASE_URL) {
                parameter("module", "account")
                parameter("action", "txlist")
                parameter("address", address)
                parameter("startblock", startBlock)
                parameter("endblock", endBlock)
                parameter("page", page)
                parameter("offset", offset)
                parameter("sort", sort)
                parameter("apikey", ApiConfig.POLYGONSCAN_API_KEY)
            }
            val result = response.body<PolygonScanResponse<List<PolygonScanTransaction>>>()
            if (result.status == "1") {
                Result.success(result.result ?: emptyList())
            } else {
                Result.failure(Exception(result.message ?: "Unknown error"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getTokenTransfers(
        address: String,
        contractAddress: String? = null,
        page: Int = 1,
        offset: Int = 50,
        sort: String = "desc"
    ): Result<List<PolygonScanTokenTransfer>> {
        return try {
            val response = client.get(ApiConfig.POLYGONSCAN_BASE_URL) {
                parameter("module", "account")
                parameter("action", "tokentx")
                parameter("address", address)
                contractAddress?.let { parameter("contractaddress", it) }
                parameter("page", page)
                parameter("offset", offset)
                parameter("sort", sort)
                parameter("apikey", ApiConfig.POLYGONSCAN_API_KEY)
            }
            val result = response.body<PolygonScanResponse<List<PolygonScanTokenTransfer>>>()
            if (result.status == "1") {
                Result.success(result.result ?: emptyList())
            } else {
                Result.failure(Exception(result.message ?: "Unknown error"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
