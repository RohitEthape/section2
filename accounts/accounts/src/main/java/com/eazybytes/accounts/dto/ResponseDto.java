package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResponseDto {

    @Schema(description = "Status Code of the Response", example = "200")
    private String statusCode;

    @Schema(description = "Status Message of the Response", example = "Account created successfully")
    private String statusMg;


}
