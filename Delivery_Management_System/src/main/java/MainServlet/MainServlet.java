package MainServlet;

import java.io.IOException; 
import java.text.SimpleDateFormat; 
import java.util.Date; 
import java.util.List; 
import jakarta.servlet.*; 
import jakarta.servlet.annotation.WebServlet; 
import jakarta.servlet.http.*; 
import com.wipro.delivery.bean.DeliveryBean; 
import com.wipro.delivery.service.Administrator; 
@WebServlet("/MainServlet") 
public class MainServlet extends HttpServlet { 
Administrator admin = new Administrator(); 
public String addRecord(HttpServletRequest request) throws Exception { 
DeliveryBean bean = new DeliveryBean(); 
bean.setDeliveryPerson(request.getParameter("deliveryPerson")); 
bean.setCustomerName(request.getParameter("customerName")); 
bean.setDeliveryItem(request.getParameter("deliveryItem")); 
bean.setStatus(request.getParameter("status")); 
bean.setRemarks(request.getParameter("remarks")); 
Date date = new SimpleDateFormat("yyyy-MM-dd") 
.parse(request.getParameter("deliveryDate")); 
bean.setDeliveryDate(date); 
return admin.addRecord(bean); 
} 
public DeliveryBean viewRecord(HttpServletRequest request) throws Exception { 
String customerName = request.getParameter("customerName"); 
Date date = new SimpleDateFormat("yyyy-MM-dd") 
.parse(request.getParameter("deliveryDate")); 
return admin.viewRecord(customerName, date); 
} 
public List<DeliveryBean> viewAllRecords(HttpServletRequest request) { 
return admin.viewAllRecords(); 
} 
protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
throws ServletException, IOException { 
String operation = req.getParameter("operation"); 
try { 
if ("newRecord".equals(operation)) { 
String result = addRecord(req); 
if ("FAIL".equals(result) || 
result.contains("INVALID") || 
result.contains("ALREADY")) { 
resp.sendRedirect("error.html"); 
} else { 
resp.sendRedirect("success.html"); 
} } 
else if ("viewRecord".equals(operation)) { 
DeliveryBean bean = viewRecord(req); 
if (bean == null) { 
req.setAttribute("message", 
"No matching records exists! Please try again!"); 
} else { 
req.setAttribute("bean", bean); 
} 
req.getRequestDispatcher("displayDelivery.jsp") 
.forward(req, resp); 
} 
else if ("viewAllRecords".equals(operation)) { 
List<DeliveryBean> list = viewAllRecords(req); 
if (list == null || list.isEmpty()) { 
req.setAttribute("message", "No records available!"); 
} else { 
req.setAttribute("list", list); 
} 
req.getRequestDispatcher("displayAllDeliveries.jsp") 
.forward(req, resp); 
} 
} catch (Exception e) { 
resp.sendRedirect("error.html"); 
}}} 
