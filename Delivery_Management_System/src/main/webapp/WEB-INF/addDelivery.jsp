<%@ page language="java" contentType="text/html; charset=UTF-8" 
pageEncoding="UTF-8"%> 
<!DOCTYPE html> 
<html><head> 
<meta charset="UTF-8"> 
<title>Delivery Entry</title> 
<style> 
body { 
font-size: 40px; 
font-family: Arial, sans-serif; 
padding: 20px; 
} 
form { 
font-size: 40px; 
line-height: 70px; 
} 
input[type=text], input[type=date] { 
font-size: 35px; 
padding: 10px; 
width: 600px; 
} 
input[type=submit] { 
font-size: 40px; 
padding: 15px 40px; 
margin-top: 20px; 
cursor: pointer; 
} 
</style></head> 
<body> 
<form action="MainServlet" method="post"> 
<input type="hidden" name="operation" value="newRecord"> 
Delivery Person: <input name="deliveryPerson" type="text"><br> 
Customer Name: <input name="customerName" type="text"><br> 
Item: <input name="deliveryItem" type="text"><br> 
Date: <input type="date" name="deliveryDate"><br> 
Status: <input name="status" type="text"><br> 
Remarks: <input name="remarks" type="text"><br> 
<input type="submit" value="Submit"> 
</form></body></html>