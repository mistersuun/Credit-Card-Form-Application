package com.etslab.creditcardformapplication.Implementation;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class FormView extends GridPane {
    private Mediator mediator;

    public FormView(Mediator mediator) {
        this.mediator = mediator;
        setPadding(new Insets(20));
        setVgap(10);
        setHgap(10);

        // Payment Method
        Label paymentMethodLabel = new Label("Mode de paiement:");
        ComboBox<String> paymentMethodCombo = new ComboBox<>();
        paymentMethodCombo.getItems().addAll("Carte de crédit", "Carte cadeau", "Paiement à la livraison");
        paymentMethodCombo.getSelectionModel().selectFirst();

        // Credit Card Fields
        Label creditCardNumberLabel = new Label("Numéro de carte:");
        TextField creditCardNumberField = new TextField();

        Label creditCardExpiryLabel = new Label("Date d'expiration:");
        TextField creditCardExpiryField = new TextField();

        Label creditCardCvvLabel = new Label("CVV:");
        TextField creditCardCvvField = new TextField();

        // Gift Card Field
        Label giftCardNumberLabel = new Label("Numéro de carte cadeau:");
        TextField giftCardNumberField = new TextField();

        // Addresses
        Label shippingAddressLabel = new Label("Adresse de livraison:");
        TextField shippingAddressField = new TextField();

        Label billingAddressLabel = new Label("Adresse de facturation:");
        TextField billingAddressField = new TextField();

        CheckBox sameAddressCheckBox = new CheckBox("Utiliser la même adresse pour la livraison et la facturation");

        // Delivery Option
        Label deliveryOptionLabel = new Label("Option de livraison:");
        ComboBox<String> deliveryOptionCombo = new ComboBox<>();
        deliveryOptionCombo.getItems().addAll("Livraison en main propre", "Se retrouver à l’extérieur", "Laisser à la porte");
        deliveryOptionCombo.getSelectionModel().selectFirst();

        // Add components to GridPane
        add(paymentMethodLabel, 0, 0);
        add(paymentMethodCombo, 1, 0);

        add(creditCardNumberLabel, 0, 1);
        add(creditCardNumberField, 1, 1);

        add(creditCardExpiryLabel, 0, 2);
        add(creditCardExpiryField, 1, 2);

        add(creditCardCvvLabel, 0, 3);
        add(creditCardCvvField, 1, 3);

        add(giftCardNumberLabel, 0, 4);
        add(giftCardNumberField, 1, 4);

        add(shippingAddressLabel, 0, 5);
        add(shippingAddressField, 1, 5);

        add(billingAddressLabel, 0, 6);
        add(billingAddressField, 1, 6);

        add(sameAddressCheckBox, 1, 7);

        add(deliveryOptionLabel, 0, 8);
        add(deliveryOptionCombo, 1, 8);

        // Set initial state via mediator
        FormMediator formMediator = (FormMediator) mediator;
        formMediator.setPaymentMethodCombo(paymentMethodCombo);
        formMediator.setCreditCardFields(creditCardNumberField, creditCardExpiryField, creditCardCvvField);
        formMediator.setGiftCardField(giftCardNumberField);
        formMediator.setDeliveryOptionCombo(deliveryOptionCombo);
        formMediator.setAddressFields(shippingAddressField, billingAddressField, sameAddressCheckBox);

        mediator.paymentMethodChanged(paymentMethodCombo.getValue());

        // Add listeners
        paymentMethodCombo.setOnAction(e -> mediator.paymentMethodChanged(paymentMethodCombo.getValue()));

        sameAddressCheckBox.setOnAction(e -> mediator.addressOptionChanged(sameAddressCheckBox.isSelected()));
    }
}
