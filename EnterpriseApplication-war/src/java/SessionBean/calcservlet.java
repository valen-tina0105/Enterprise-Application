/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package SessionBean;

import jakarta.ejb.EJB;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author valen
 */
public class calcservlet extends HttpServlet {

    @EJB
    private calcbeanLocal calcbean;
    

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet calclservlet</title>");
            out.println("<link rel=\"stylesheet\" href=\"style.css\">");
            out.println("</head>");
            out.println("<body>");
            String formType = request.getParameter("formType");
            int a = Integer.parseInt(request.getParameter("t1"));
            int b = 0;
            if (!"elevar".equals(formType)) {
                b = Integer.parseInt(request.getParameter("t2"));
            }
            if ("add".equals(formType)) {
                out.println("<h1>SUM = " + calcbean.addition(a, b) + "</h1>");
            } else if ("restar".equals(formType)) {
                out.println("<h1>RESTAR = " + calcbean.restar(a, b) + "</h1>");
            } else if ("multiplicar".equals(formType)) {
                out.println("<h1>MULTIPLICAR = " + calcbean.multiplicar(a, b) + "</h1>");
            } else if ("dividir".equals(formType)) {
                if (b == 0) {
                    out.println("<h1>No puedes dividir por 0</h1>");
                } else {
                    out.println("<h1>DIVIDIR = " + calcbean.dividir(a, b) + "</h1>");
                }
            } else if ("modulo".equals(formType)) {
                if (b == 0) {
                    out.println("<h1>No puedes hacer modulo de 0</h1>");
                } else {
                    out.println("<h1>MODULO = " + calcbean.modulo(a, b) + "</h1>");
                }
            } else if ("elevar".equals(formType)) {
                out.println("<h1>ELEVAR = " + calcbean.elevar(a) + "</h1>");
            }
            out.println("<a href=\"calcjsp.jsp\">Volver a la calculadora</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
