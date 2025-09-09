package ASSIGN;
import java.util.*;

public class RMAService {
 private List<ReturnRequest> requests = new ArrayList<>();
 private List<Refund> refunds = new ArrayList<>();

 public ReturnRequest createReturnRequest(String rmaId, String orderId, String reason, String condition) {
     ReturnRequest req = ReturnRequest.createRMA(rmaId, orderId, reason, condition);
     requests.add(req);
     return req;
 }

 public void inspectItem(ReturnRequest req) {
     if (req.getCondition().equalsIgnoreCase("Good")) {
         req.setStatus("APPROVED");
         System.out.println("Item approved for refund.");
     } else {
         req.setStatus("DENIED");
         System.out.println("Item denied for refund.");
     }
 }

 public void processRefund(ReturnRequest req, Refund refund) {
     if (req.getStatus().equals("APPROVED")) {
         refund.processRefund();  
         refunds.add(refund);
         req.setStatus("REFUNDED");
     } else {
         System.out.println("Refund cannot be processed. Current status: " + req.getStatus());
     }
 }

 public void printSummary() {
     System.out.println("\n===== DAILY SUMMARY =====");
     for (ReturnRequest r : requests) r.printReturnDetails();
     for (Refund ref : refunds) ref.printRefundDetails();
 }
}

