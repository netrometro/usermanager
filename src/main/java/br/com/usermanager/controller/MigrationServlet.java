package br.com.usermanager.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.usermanager.migration.MigrationService;

@WebServlet("/admin/migration")
public class MigrationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        MigrationService service = new MigrationService();

        service.executeMigrations();

        response.getWriter().println("Infraestrutura de migrations inicializada.");
    }
}