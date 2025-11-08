package com.inventory.servlet;

import com.inventory.dao.InventoryDAO;
import com.inventory.model.Inventory;
import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ViewInventoryServlet extends HttpServlet {
    private InventoryDAO dao;

    public void init() { dao = new InventoryDAO(); }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Inventory> list = dao.selectAllItems();
        req.setAttribute("list", list);
        RequestDispatcher rd = req.getRequestDispatcher("view.jsp");
        rd.forward(req, resp);
    }
}
