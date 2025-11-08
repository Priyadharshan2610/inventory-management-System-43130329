

import java.io.*;
import java.util.*;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AddInventoryServlet extends HttpServlet {
    // static list acts as in-memory storage
    private static List<Item> inventory = new ArrayList<>();

    // inner class for storing item info
    static class Item {
        String name, category;
        int quantity;
        double price;
        Item(String name, String category, int quantity, double price) {
            this.name = name;
            this.category = category;
            this.quantity = quantity;
            this.price = price;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String category = request.getParameter("category");
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        double price = Double.parseDouble(request.getParameter("price"));

        // Save to in-memory list
        inventory.add(new Item(name, category, quantity, price));

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h2>Item added successfully!</h2>");
        out.println("<a href='list'>View All Items</a>");
    }

    // Display saved items
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h2>Inventory List</h2>");
        out.println("<table border='1'><tr><th>Name</th><th>Category</th><th>Qty</th><th>Price</th></tr>");
        for (Item i : inventory) {
            out.println("<tr><td>" + i.name + "</td><td>" + i.category + "</td><td>"
                    + i.quantity + "</td><td>" + i.price + "</td></tr>");
        }
        out.println("</table>");
    }
}
