package ASSIGN;
import java.util.*;

public class RMAppMain {
 public static void main(String[] args) {
     RMAService service = new RMAService();

     Order order1 = new Order("ORD001", "Rithika", Arrays.asList("Shoes", "Bag"), 2500.0, new Date());
     order1.printOrderDetails();

     ReturnRequest rma1 = service.createReturnRequest("RMA1001", order1.getOrderId(), "Size Issue", "Good");
     rma1.printReturnDetails();

     service.inspectItem(rma1);

     Refund refund1 = new CardRefund("REF001", rma1.getRmaId(), order1.getTotalAmount());
     service.processRefund(rma1, refund1);

     Order order2 = new Order("ORD002", "Janani", Arrays.asList("Watch"), 5000.0, new Date());
     ReturnRequest rma2 = service.createReturnRequest("RMA1002", order2.getOrderId(), "Defective", "Bad");
     service.inspectItem(rma2);

     Refund refund2 = new WalletRefund("REF002", rma2.getRmaId(), order2.getTotalAmount());
     service.processRefund(rma2, refund2);

     service.printSummary();
 }
}
