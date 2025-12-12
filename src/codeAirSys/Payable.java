package codeAirSys;

public interface Payable {
    boolean validatePayment();
    void processPayment();
    default void printReceipt() {
        System.out.println("------- Payment Receipt --------");
        System.out.println("Processing receipt generation...");
    }
}
