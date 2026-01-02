<%@ page import="com.wipro.delivery.bean.DeliveryBean" %> 
<!DOCTYPE html> 
<html><head> 
<title>Delivery Details</title> 
</head><body> 
<h3>Delivery Details</h3> 
<% 
DeliveryBean bean = (DeliveryBean) request.getAttribute("bean"); 
String message = (String) request.getAttribute("message"); 
if (bean == null) { 
%><p>No matching records exists! Please try again!</p> 
<%} else {%> 
Delivery ID: <%= bean.getDeliveryId() %><br><br> 
Delivery Person: <%= bean.getDeliveryPerson() %><br><br> 
Customer Name: <%= bean.getCustomerName() %><br><br> 
Delivery Item: <%= bean.getDeliveryItem() %><br><br> 
Delivery Date: <%= bean.getDeliveryDate() %><br><br> 
Status: <%= bean.getStatus() %><br><br> 
Remarks: <%= bean.getRemarks() %> 
<%}%> 
</body></html>>