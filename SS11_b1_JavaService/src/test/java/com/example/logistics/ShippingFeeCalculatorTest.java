package com.example.logistics;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    void calculatesBaseWeightFeeWhenWeightIsAtMostOneKgAndDistanceIsUnderTenKm() {
        double fee = calculator.calculateFee(1, 9);

        assertThat(fee).isEqualTo(50_000);
    }

    @Test
    void calculatesIntegerAdditionalWeightAndMediumDistanceFee() {
        double fee = calculator.calculateFee(3, 20);

        assertThat(fee).isEqualTo(170_000);
    }

    @Test
    void roundsFractionalAdditionalWeightUpForLongDistanceOrders() {
        assertThat(calculator.calculateFee(1.5, 60)).isEqualTo(300_000);
        assertThat(calculator.calculateFee(2.3, 55)).isEqualTo(290_000);
    }

    @Test
    void calculatesDistanceFeeAtExactlyTenKm() {
        double fee = calculator.calculateFee(2, 10);

        assertThat(fee).isEqualTo(110_000);
    }

    @Test
    void calculatesDistanceFeeJustBelowFiftyKm() {
        double fee = calculator.calculateFee(1, 49);

        assertThat(fee).isEqualTo(295_000);
    }

    @Test
    void calculatesDistanceFeeAtExactlyFiftyKm() {
        double fee = calculator.calculateFee(2, 50);

        assertThat(fee).isEqualTo(260_000);
    }

    @Test
    void throwsExceptionWhenWeightOrDistanceIsNotPositive() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");

        assertThatThrownBy(() -> calculator.calculateFee(1, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}
