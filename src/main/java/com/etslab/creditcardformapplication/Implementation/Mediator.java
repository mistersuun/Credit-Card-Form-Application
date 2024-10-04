package com.etslab.creditcardformapplication.Implementation;

public interface Mediator {
    void paymentMethodChanged(String method);
    void addressOptionChanged(boolean useSame);
}
