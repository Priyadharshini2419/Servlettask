<!DOCTYPE html> 
<html><head> 
<title>View Delivery</title> 
</head><body> 
<h3>View Delivery Record</h3> 
<form action="MainServlet" method="post"> 
<input type="hidden" name="operation" value="viewRecord"> 
Customer Name:<input type="text" name="customerName"><br><br> 
Delivery Date:<input type="date" name="deliveryDate"><br><br> 
<input type="submit" value="View"> 
</form> 
</body></html>