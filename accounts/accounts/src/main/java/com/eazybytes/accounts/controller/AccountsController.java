package com.eazybytes.accounts.controller;

import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.dto.ResponseDto;
import com.eazybytes.accounts.service.AccountsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.swing.plaf.PanelUI;

@RestController
@RequestMapping(path = "/accounts", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
@Tag(name = "Accounts Controller", description = "APIs for Managing Accounts")
public class AccountsController {

    @Autowired
    private  AccountsService accountsService;

    @ApiResponse(responseCode = "201", description = AccountsConstants.MESSAGE_201)
    @Operation(summary = "Create Account", description = "API to create a new account for a customer")
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto) {


       ResponseDto responseDto =  accountsService.createAccount(customerDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(responseDto);
    }

    @Operation(summary = "Fetch Account", description = "API to fetch account details based on mobile number")
    @GetMapping("/fetchAccount")
    public ResponseEntity<CustomerDto> fetchAccount( @RequestParam String mobileNumber) {
        CustomerDto customerDto = accountsService.fetchAccount(mobileNumber);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(customerDto);
    }
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Account updated successfully"),
                    @ApiResponse(responseCode = "304", description = "Account not modified")
            }
    )
    @Operation(summary = "Update Account", description = "API to update account details for a customer")
    @PutMapping("/update")
    public ResponseEntity<Boolean> updateAccount(@Valid @RequestBody CustomerDto customerDto) {
        boolean isUpdated = accountsService.updateAccount(customerDto);
        if(!isUpdated) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(isUpdated);
        }
        return ResponseEntity
                .status(HttpStatus.NOT_MODIFIED)
                .body(isUpdated);
    }

    @Operation(summary = "Delete Account", description = "API to delete account based on mobile number")
    @DeleteMapping("/delete")
    public ResponseEntity<Boolean> deleteAccount( @RequestParam String mobileNumber) {
        boolean isDeleted = accountsService.deleteAccount(mobileNumber);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(isDeleted);
    }
}
