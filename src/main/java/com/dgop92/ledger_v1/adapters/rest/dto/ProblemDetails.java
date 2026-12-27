package com.dgop92.ledger_v1.adapters.rest.dto;

public record ProblemDetails(
    String type, String title, int status, String detail, String errorCode) {}
