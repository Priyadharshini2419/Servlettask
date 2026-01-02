package com.wipro.delivery.dao;

import java.sql.*; 
import java.text.SimpleDateFormat; 
import java.util.ArrayList; 
import java.util.Date; 
import java.util.List; 
import com.wipro.delivery.bean.DeliveryBean; 
import com.wipro.delivery.util.DBUtil; 
public class DeliveryDAO { 
public String createRecord(DeliveryBean bean) { 
String result = "FAIL"; 
try (Connection con = DBUtil.getDBConnection()) { 
String sql = "INSERT INTO DELIVERY_TB VALUES(?,?,?,?,?,?,?)"; 
PreparedStatement ps = con.prepareStatement(sql); 
ps.setString(1, bean.getDeliveryId()); 
ps.setString(2, bean.getDeliveryPerson()); 
ps.setString(3, bean.getCustomerName()); 
ps.setString(4, bean.getDeliveryItem()); 
ps.setDate(5, new java.sql.Date(bean.getDeliveryDate().getTime())); 
ps.setString(6, bean.getStatus()); 
ps.setString(7, bean.getRemarks()); 
int rows = ps.executeUpdate(); 
if (rows > 0) { 
result = bean.getDeliveryId(); 
} 
} catch (Exception e) { 
e.printStackTrace(); 
} 
return result; 
} 
public DeliveryBean fetchRecord(String customerName, Date deliveryDate) { 
DeliveryBean bean = null; 
try (Connection con = DBUtil.getDBConnection()) { 
String sql = "SELECT * FROM DELIVERY_TB WHERE CUSTOMERNAME=? AND  DELIVERY_DATE=?"; 
PreparedStatement ps = con.prepareStatement(sql); 
ps.setString(1, customerName); 
ps.setDate(2, new java.sql.Date(deliveryDate.getTime())); 
ResultSet rs = ps.executeQuery(); 
if (rs.next()) { 
bean = new DeliveryBean(); 
bean.setDeliveryId(rs.getString(1)); 
bean.setDeliveryPerson(rs.getString(2)); 
bean.setCustomerName(rs.getString(3)); 
bean.setDeliveryItem(rs.getString(4)); 
bean.setDeliveryDate(rs.getDate(5)); 
bean.setStatus(rs.getString(6)); 
bean.setRemarks(rs.getString(7)); 
} 
} catch (Exception e) { 
e.printStackTrace(); 
} 
return bean;} 
public boolean recordExists(String customerName, Date deliveryDate) { 
return fetchRecord(customerName, deliveryDate) != null; 
} 
public String generateDeliveryID(String customerName, Date deliveryDate) { 
String id = ""; 
try (Connection con = DBUtil.getDBConnection()) { 
SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd"); 
String datePart = format.format(deliveryDate); 
String namePart = customerName.substring(0, 2).toUpperCase(); 
Statement st = con.createStatement(); 
ResultSet rs = st.executeQuery("SELECT DELIVERY_SEQ.NEXTVAL FROM DUAL"); 
if (rs.next()) { 
id = datePart + namePart + rs.getInt(1); 
} 
} catch (Exception e) { 
e.printStackTrace(); 
} 
return id; 
} 
public List<DeliveryBean> fetchAllRecords() { 
List<DeliveryBean> list = new ArrayList<>(); 
try (Connection con = DBUtil.getDBConnection()) { 
Statement st = con.createStatement(); 
ResultSet rs = st.executeQuery("SELECT * FROM DELIVERY_TB"); 
while (rs.next()) { 
DeliveryBean bean = new DeliveryBean(); 
bean.setDeliveryId(rs.getString(1)); 
bean.setDeliveryPerson(rs.getString(2)); 
bean.setCustomerName(rs.getString(3)); 
bean.setDeliveryItem(rs.getString(4)); 
bean.setDeliveryDate(rs.getDate(5)); 
bean.setStatus(rs.getString(6)); 
bean.setRemarks(rs.getString(7)); 
list.add(bean); 
} 
} catch (Exception e) { 
e.printStackTrace(); 
} 
return list; 
}} 
