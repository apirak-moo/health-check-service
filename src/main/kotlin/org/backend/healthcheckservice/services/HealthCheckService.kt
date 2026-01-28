package org.backend.healthcheckservice.services

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.backend.healthcheckservice.dtos.HealthCheckResponse
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import java.io.IOException
import javax.net.ssl.SSLHandshakeException

@Service
class HealthCheckService(
    private val okHttpClient: OkHttpClient
) : IHealthCheckService {

    override suspend fun healthCheck(host: String): HealthCheckResponse {
        val result = HealthCheckResponse(
            host = host,
            statusCode = null,
            statusMessage = null,
            ssl = null,
            errors = mutableMapOf()
        )
        try {
            val request = Request.Builder().url(host).build()
            withContext(Dispatchers.IO) {
                okHttpClient.newCall(request).execute().use { response ->
                    result.statusCode = response.code
                    result.statusMessage = HttpStatus.resolve(response.code) ?: HttpStatus.INTERNAL_SERVER_ERROR
                    result.ssl = response.request.url.isHttps
                    if (!result.ssl!!) {
                        result.errors["ssl"] = "plain http"
                    }
                }
            }
        }
        catch (e: SSLHandshakeException) {
            result.ssl = false
            result.errors["ssl"] = e.message ?: "ssl handshake failed"
        }
        catch (e: IOException) {
            result.errors["network"] = e.message ?: "network error"
        }
        catch (e: Exception) {
            result.errors["unknown"] = e.message ?: "unknown error"
        }
        return result
    }

    override suspend fun healthChecks(hosts: List<String>): List<HealthCheckResponse> {
        return supervisorScope {
            hosts.map { host ->
                async {
                    try {
                        healthCheck(host)
                    }
                    catch (e: Exception) {
                        HealthCheckResponse(
                            host = host,
                            statusCode = null,
                            statusMessage = null,
                            ssl = null,
                            errors = mutableMapOf("fatal" to (e.message ?: "error"))
                        )
                    }
                }
            }.awaitAll()
        }
    }

}