package ASSIGN;
import java.util.*;

public class Refund {
 protected String refundId;
 protected String rmaId;
 protected String method;
 protected double amount;
 protected Date processedDate;
 public Refund(String refundId, String rmaId, String method, double amount) {
     this.refundId = refundId;
     this.rmaId = rmaId;
     this.method = method;
     this.amount = amount;
     this.processedDate = new Date();
 }
 public String getRefundId() { return refundId; }
 public String getRmaId() { return rmaId; }
 public String getMethod() { return method; }
 public double getAmount() { return amount; }
 public Date getProcessedDate() { return processedDate; }

 public void processRefund() {
     System.out.println("Processing generic refund of " + amount + " via " + method);
 }

 public void printRefundDetails() {
     System.out.println("Refund ID: " + refundId + ", RMA: " + rmaId + ", Method: " + method + 
                        ", Amount: " + amount + ", Date: " + processedDate);
 }
}

class CardRefund extends Refund {
 public CardRefund(String refundId, String rmaId, double amount) {
     super(refundId, rmaId, "Card", amount);
 }

 @Override
 public void processRefund() {
     System.out.println("Refund of " + amount + " processed back to Card.");
 }
}

class WalletRefund extends Refund {
 public WalletRefund(String refundId, String rmaId, double amount) {
     super(refundId, rmaId, "Wallet", amount);
 }

 @Override
 public void processRefund() {
     System.out.println("Refund of " + amount + " added to Wallet balance.");
 }
}

