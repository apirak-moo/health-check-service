package org.backend.healthcheckservice.services

import org.backend.healthcheckservice.dtos.HealthCheckResponse

interface IHealthCheckService {
    suspend fun healthCheck(host: String): HealthCheckResponse
    suspend fun healthChecks(hosts: List<String>): List<HealthCheckResponse>
}