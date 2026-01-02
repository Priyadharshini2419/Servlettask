<%@ page import="java.util.*, com.wipro.delivery.bean.DeliveryBean" %> 
<!DOCTYPE html> 
<html><head> 
<title>All Deliveries</title> 
</head><body> 
<h3>All Delivery Records</h3> 
<% 
List<DeliveryBean> list = (List<DeliveryBean>) request.getAttribute("list"); 
if (list == null || list.isEmpty()) { 
%><p>No records available!</p> 
<% 
} else { 
for (DeliveryBean b : list) { 
%><hr> 
Delivery ID: <%= b.getDeliveryId() %><br> 
Customer Name: <%= b.getCustomerName() %><br> 
Delivery Person: <%= b.getDeliveryPerson() %><br> 
Item: <%= b.getDeliveryItem() %><br> 
Date: <%= b.getDeliveryDate() %><br> 
Status: <%= b.getStatus() %><br> 
Remarks: <%= b.getRemarks() %> 
<%}}%> 
</body></html>