package com.etslab.creditcardformapplication.Implementation;

import javafx.scene.control.ComboBox;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;

public class FormMediator implements Mediator {
    private ComboBox<String> paymentMethodCombo;
    private TextField creditCardNumberField;
    private TextField creditCardExpiryField;
    private TextField creditCardCvvField;
    private TextField giftCardNumberField;
    private ComboBox<String> deliveryOptionCombo;
    private TextField shippingAddressField;
    private TextField billingAddressField;
    private CheckBox sameAddressCheckBox;

    // Setters for components
    public void setPaymentMethodCombo(ComboBox<String> paymentMethodCombo) {
        this.paymentMethodCombo = paymentMethodCombo;
    }

    public void setCreditCardFields(TextField number, TextField expiry, TextField cvv) {
        this.creditCardNumberField = number;
        this.creditCardExpiryField = expiry;
        this.creditCardCvvField = cvv;
    }

    public void setGiftCardField(TextField giftCardNumberField) {
        this.giftCardNumberField = giftCardNumberField;
    }

    public void setDeliveryOptionCombo(ComboBox<String> deliveryOptionCombo) {
        this.deliveryOptionCombo = deliveryOptionCombo;
    }

    public void setAddressFields(TextField shipping, TextField billing, CheckBox sameAddress) {
        this.shippingAddressField = shipping;
        this.billingAddressField = billing;
        this.sameAddressCheckBox = sameAddress;
    }

    // Mediator methods
    @Override
    public void paymentMethodChanged(String method) {
        switch (method) {
            case "Carte de crédit":
                creditCardNumberField.setDisable(false);
                creditCardExpiryField.setDisable(false);
                creditCardCvvField.setDisable(false);
                giftCardNumberField.setDisable(true);
                // All delivery options are available
                deliveryOptionCombo.getItems().setAll("Livraison en main propre", "Se retrouver à l’extérieur", "Laisser à la porte");
                break;
            case "Carte cadeau":
                creditCardNumberField.setDisable(true);
                creditCardExpiryField.setDisable(true);
                creditCardCvvField.setDisable(true);
                giftCardNumberField.setDisable(false);
                // All delivery options are available
                deliveryOptionCombo.getItems().setAll("Livraison en main propre", "Se retrouver à l’extérieur", "Laisser à la porte");
                break;
            case "Paiement à la livraison":
                creditCardNumberField.setDisable(true);
                creditCardExpiryField.setDisable(true);
                creditCardCvvField.setDisable(true);
                giftCardNumberField.setDisable(true);
                // "Laisser à la porte" option is not available
                deliveryOptionCombo.getItems().setAll("Livraison en main propre", "Se retrouver à l’extérieur");
                break;
        }
    }

    @Override
    public void addressOptionChanged(boolean useSame) {
        if (useSame) {
            billingAddressField.setDisable(true);
            billingAddressField.setText(shippingAddressField.getText());
            shippingAddressField.textProperty().addListener((obs, oldText, newText) -> {
                billingAddressField.setText(newText);
            });
        } else {
            billingAddressField.setDisable(false);
            billingAddressField.setText("");
        }
    }
}
