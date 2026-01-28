package org.backend.healthcheckservice.dtos

import com.fasterxml.jackson.annotation.JsonProperty
import org.springframework.http.HttpStatus

data class HealthCheckResponse(

    @JsonProperty("host")
    val host: String,

    @JsonProperty("status_code")
    var statusCode: Int? = null,

    @JsonProperty("status_message")
    var statusMessage: HttpStatus? = null,

    @JsonProperty("ssl")
    var ssl: Boolean? = null,

    @JsonProperty("errors_message")
    var errors: MutableMap<String, String> = mutableMapOf(),

    )
