package org.backend.healthcheckservice.controllers

import jakarta.validation.Valid
import org.backend.healthcheckservice.dtos.HealthCheckRequest
import org.backend.healthcheckservice.dtos.HealthCheckRequests
import org.backend.healthcheckservice.dtos.HealthCheckResponse
import org.backend.healthcheckservice.services.IHealthCheckService
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(path = ["/health-checks"])
class HealthCheckController(
    private val healthCheckService: IHealthCheckService
) {

    @PostMapping(consumes = [MediaType.APPLICATION_JSON_VALUE])
    public suspend fun healthCheck(@Valid @RequestBody request: HealthCheckRequest): ResponseEntity<HealthCheckResponse> {
        val response = healthCheckService.healthCheck(request.host)
        return ResponseEntity.ok(response)
    }

    @PostMapping(path = ["/batch"], consumes = [MediaType.APPLICATION_JSON_VALUE])
    public suspend fun allHealthChecks(@Valid @RequestBody request: HealthCheckRequests): ResponseEntity<List<HealthCheckResponse>> {
        val response = healthCheckService.healthChecks(request.hosts)
        return ResponseEntity.ok(response)
    }

}