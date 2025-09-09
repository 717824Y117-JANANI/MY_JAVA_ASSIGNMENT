package ASSIGN;
import java.util.*;

public class ReturnRequest {
 private String rmaId;
 private String orderId;
 private String reason;
 private String condition;
 private String status;  
 
 public ReturnRequest(String rmaId, String orderId, String reason, String condition) {
     this.rmaId = rmaId;
     this.orderId = orderId;
     this.reason = reason;
     this.condition = condition;
     this.status = "REQUESTED";
 }

 public String getRmaId() { return rmaId; }
 public String getOrderId() { return orderId; }
 public String getReason() { return reason; }
 public String getCondition() { return condition; }
 public String getStatus() { return status; }

 public void setStatus(String status) {
     if (status.equals("APPROVED") || status.equals("DENIED") || status.equals("REFUNDED"))
         this.status = status;
 }

 public void printReturnDetails() {
     System.out.println("RMA ID: " + rmaId + ", Order: " + orderId + ", Reason: " + reason + 
                        ", Condition: " + condition + ", Status: " + status);
 }

 public static ReturnRequest createRMA(String rmaId, String orderId, String reason, String condition) {
     return new ReturnRequest(rmaId, orderId, reason, condition);
 }

 public static ReturnRequest createRMA(String rmaId, String orderId, String reason, String condition, List<String> photos) {
     System.out.println("Photos uploaded for RMA: " + photos);
     return new ReturnRequest(rmaId, orderId, reason, condition);
 }
}

