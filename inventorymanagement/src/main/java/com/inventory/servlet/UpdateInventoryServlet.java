package com.inventory.servlet;

import com.inventory.dao.InventoryDAO;
import com.inventory.model.Inventory;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class UpdateInventoryServlet extends HttpServlet {
    private InventoryDAO dao;

    public void init() { dao = new InventoryDAO(); }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Inventory i = new Inventory();
        i.setId(Integer.parseInt(req.getParameter("id")));
        i.setProductName(req.getParameter("productName"));
        i.setSku(req.getParameter("sku"));
        i.setCategory(req.getParameter("category"));
        i.setQuantity(Integer.parseInt(req.getParameter("quantity")));
        i.setSupplier(req.getParameter("supplier"));
        i.setPrice(Double.parseDouble(req.getParameter("price")));
        i.setLocation(req.getParameter("location"));

        dao.updateItem(i);
        resp.sendRedirect("view");
    }
}
