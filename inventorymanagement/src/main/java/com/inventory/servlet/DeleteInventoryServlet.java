package com.inventory.servlet;

import com.inventory.dao.InventoryDAO;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DeleteInventoryServlet extends HttpServlet {
    private InventoryDAO dao;

    public void init() { dao = new InventoryDAO(); }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        dao.deleteItem(id);
        resp.sendRedirect("view");
    }
}
