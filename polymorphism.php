<?php
declare(strict_types=1);

// Name: Papa Yaw Mensah Adonteng-Kissi
// Student ID: 22453480
// PHP Polymorphism Example

interface PaymentMethod
{
    public function pay(float $amount): string;
}

class CreditCardPayment implements PaymentMethod
{
    public function pay(float $amount): string
    {
        return "Paid GHS " . number_format($amount, 2) . " by credit card.";
    }
}

class MobileMoneyPayment implements PaymentMethod
{
    public function pay(float $amount): string
    {
        return "Paid GHS " . number_format($amount, 2) . " by mobile money.";
    }
}

class CashPayment implements PaymentMethod
{
    public function pay(float $amount): string
    {
        return "Paid GHS " . number_format($amount, 2) . " in cash.";
    }
}

function processPayment(PaymentMethod $payment, float $amount): void
{
    echo $payment->pay($amount) . PHP_EOL;
}

echo "===== PHP POLYMORPHISM TEST =====" . PHP_EOL;

$payments = [
    new CreditCardPayment(),
    new MobileMoneyPayment(),
    new CashPayment(),
];

foreach ($payments as $payment) {
    processPayment($payment, 50.00);
}
