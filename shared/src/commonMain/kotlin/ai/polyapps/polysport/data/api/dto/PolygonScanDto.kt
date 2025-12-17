package ai.polyapps.polysport.data.api.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PolygonScanResponse<T>(
    val status: String? = null,
    val message: String? = null,
    val result: T? = null
)

@Serializable
data class PolygonScanTransaction(
    val blockNumber: String? = null,
    val timeStamp: String? = null,
    val hash: String? = null,
    val from: String? = null,
    val to: String? = null,
    val value: String? = null,
    val gas: String? = null,
    val gasPrice: String? = null,
    val gasUsed: String? = null,
    @SerialName("contractAddress")
    val contractAddress: String? = null,
    val tokenName: String? = null,
    val tokenSymbol: String? = null,
    val tokenDecimal: String? = null
)

@Serializable
data class PolygonScanTokenTransfer(
    val blockNumber: String? = null,
    val timeStamp: String? = null,
    val hash: String? = null,
    val from: String? = null,
    val to: String? = null,
    val value: String? = null,
    val tokenName: String? = null,
    val tokenSymbol: String? = null,
    val tokenDecimal: String? = null,
    val contractAddress: String? = null
)
