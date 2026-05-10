package com.payflow.orchestration.model;

public enum TransactionState {

    CREATED,

    ROUTE_SELECTED,

    AUTH_INITIATED,

    AUTHORISED,

    AUTH_FAILED,

    AUTH_EXPIRED,

    CAPTURE_INITIATED,

    CAPTURED,

    PARTIALLY_CAPTURED,

    CAPTURE_FAILED,

    VOID_INITIATED,

    SETTLED,

    REFUND_INITIATED,

    REFUNDED,

    PARTIALLY_REFUNDED,

    REFUND_FAILED,

    ABANDONED,

    FAILED
}