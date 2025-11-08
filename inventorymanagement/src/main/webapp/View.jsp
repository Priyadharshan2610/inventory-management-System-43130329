<%@ page import="java.util.*,com.inventory.model.Inventory" %>
<html>
<head><title>View Inventory</title></head>
<body>
<h3>Inventory List</h3>
<table border="1" cellpadding="8">
<tr>
<th>ID</th><th>Product</th><th>SKU</th><th>Qty</th><th>Price</th><th>Actions</th>
</tr>
<%
  List<Inventory> list = (List<Inventory>) request.getAttribute("list");
  if(list != null){
    for(Inventory i : list){
%>
<tr>
<td><%=i.getId()%></td>
<td><%=i.getProductName()%></td>
<td><%=i.getSku()%></td>
<td><%=i.getQuantity()%></td>
<td><%=i.getPrice()%></td>
<td>
  <form action="delete" method="get" style="display:inline;">
    <input type="hidden" name="id" value="<%=i.getId()%>">
    <input type="submit" value="Delete">
  </form>
</td>
</tr>
<%
    }
  }
%>
</table>
<br><a href="add.html">Add New</a> | <a href="index.html">Home</a>
</body>
</html>
