/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.crudp.controlador;

import com.mycompany.crudp.modelo.Producto;
import com.mycompany.crudp.modelo.dao.ProductoDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author JordyN
 */
public class ProductoControlador extends HttpServlet {

    private ProductoDAO proDao = new ProductoDAO();
    private final String pagListar = "/vista/listar.jsp";
    private final String pagNuevo = "/vista/nuevo.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String accion = request.getParameter("accion");

        switch (accion) {
            case "listar":
                listar(request, response);
                break;
            case "nuevo":
                nuevo(request, response);
                break;
            case "guardar":
                guardar(request, response);
                break;
            case "editar":
                editar(request, response);
                break;
            case "eliminar":
                eliminar(request, response);
                break;
            case "imprimir":
                imprimirPDF(request, response);
                break;
            case "venta":
                mostrarFormularioVenta(request, response);
                break;
            case "vender":
                vender(request, response);
                break;
            default:
                throw new AssertionError();
        }
    }

    private void mostrarFormularioVenta(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/vista/venta.jsp").forward(request, response);
    }

    private void vender(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id_producto = Integer.parseInt(request.getParameter("codigo")); 
        int cantidad = Integer.parseInt(request.getParameter("cantidad"));  

        boolean exito = proDao.venderProducto(id_producto, cantidad);

        if (exito) {
            request.setAttribute("mensaje", "Venta realizada con éxito. Stock actualizado.");
        } else {
            request.setAttribute("error", "No hay suficiente stock o el producto no existe.");
        }

        request.getRequestDispatcher("/vista/venta.jsp").forward(request, response);
    }

    private void imprimirPDF(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "inline; filename=factura_productos.pdf");

        try {
            com.itextpdf.text.Document documento = new com.itextpdf.text.Document();
            com.itextpdf.text.pdf.PdfWriter.getInstance(documento, response.getOutputStream());
            documento.open();

            // --- LOGO Y ENCABEZADO --- //
            String logoPath = getServletContext().getRealPath("/img/logo.png");
            com.itextpdf.text.Image logo = com.itextpdf.text.Image.getInstance(logoPath);
            logo.scaleToFit(120, 120); // 🔹 Logo más grande
            logo.setAlignment(com.itextpdf.text.Element.ALIGN_LEFT);

            // Fuente principal
            com.itextpdf.text.Font fontTitulo = new com.itextpdf.text.Font(
                    com.itextpdf.text.Font.FontFamily.HELVETICA, 18, com.itextpdf.text.Font.BOLD,
                    new com.itextpdf.text.BaseColor(0, 51, 102)); // Azul oscuro elegante

            com.itextpdf.text.Font fontTexto = new com.itextpdf.text.Font(
                    com.itextpdf.text.Font.FontFamily.HELVETICA, 12, com.itextpdf.text.Font.NORMAL,
                    com.itextpdf.text.BaseColor.DARK_GRAY);

            // Información de la empresa
            com.itextpdf.text.Paragraph nombreEmpresa = new com.itextpdf.text.Paragraph("TIENDA DE ROPA PRO-25 S.A", fontTitulo);
            com.itextpdf.text.Paragraph infoEmpresa = new com.itextpdf.text.Paragraph(
                    "Dirección: 7a Avenida 14-25, Zona 1, Ciudad de Guatemala\n"
                    + "Teléfono: (502) 2456-8921 | NIT: 7854632-9\n"
                    + "Correo: contacto@pro25.com.gt",
                    fontTexto
            );
            nombreEmpresa.setSpacingAfter(4f);
            infoEmpresa.setSpacingBefore(0f);

            // Creamos una tabla de 2 columnas para colocar logo y texto juntos
            com.itextpdf.text.pdf.PdfPTable encabezado = new com.itextpdf.text.pdf.PdfPTable(2);
            encabezado.setWidthPercentage(100);
            encabezado.setWidths(new float[]{1.2f, 3f});
            encabezado.getDefaultCell().setBorder(com.itextpdf.text.Rectangle.NO_BORDER);

            // Celda del logo
            com.itextpdf.text.pdf.PdfPCell celdaLogo = new com.itextpdf.text.pdf.PdfPCell(logo);
            celdaLogo.setBorder(com.itextpdf.text.Rectangle.NO_BORDER);
            celdaLogo.setVerticalAlignment(com.itextpdf.text.Element.ALIGN_MIDDLE);
            encabezado.addCell(celdaLogo);

            // Celda de texto
            com.itextpdf.text.pdf.PdfPCell celdaTexto = new com.itextpdf.text.pdf.PdfPCell();
            celdaTexto.addElement(nombreEmpresa);
            celdaTexto.addElement(infoEmpresa);
            celdaTexto.setBorder(com.itextpdf.text.Rectangle.NO_BORDER);
            celdaTexto.setVerticalAlignment(com.itextpdf.text.Element.ALIGN_MIDDLE);
            encabezado.addCell(celdaTexto);

            documento.add(encabezado);
            documento.add(new com.itextpdf.text.Paragraph(" "));

            // --- TÍTULO CENTRAL --- //
            com.itextpdf.text.Paragraph titulo = new com.itextpdf.text.Paragraph(
                    "DETALLE DE PRODUCTOS",
                    new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 15, com.itextpdf.text.Font.BOLD)
            );
            titulo.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            titulo.setSpacingAfter(10f);
            documento.add(titulo);

            // --- TABLA DE PRODUCTOS --- //
            com.itextpdf.text.pdf.PdfPTable tabla = new com.itextpdf.text.pdf.PdfPTable(6);
            tabla.setWidthPercentage(100);

            com.itextpdf.text.Font fontEncabezado = new com.itextpdf.text.Font(
                    com.itextpdf.text.Font.FontFamily.HELVETICA, 12, com.itextpdf.text.Font.BOLD,
                    com.itextpdf.text.BaseColor.WHITE
            );
            com.itextpdf.text.BaseColor colorFondo = new com.itextpdf.text.BaseColor(0, 121, 182);

            String[] encabezados = {"Nombre", "Categoría", "Talla", "Color", "Precio", "Stock"};
            for (String tituloCol : encabezados) {
                com.itextpdf.text.pdf.PdfPCell celda = new com.itextpdf.text.pdf.PdfPCell(
                        new com.itextpdf.text.Phrase(tituloCol, fontEncabezado)
                );
                celda.setBackgroundColor(colorFondo);
                celda.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
                celda.setPadding(6);
                tabla.addCell(celda);
            }

            double totalPrecio = 0;
            int totalStock = 0;

            for (Producto p : proDao.ListarTodos()) {
                tabla.addCell(p.getNombre());
                tabla.addCell(p.getCategoria());
                tabla.addCell(p.getTalla());
                tabla.addCell(p.getColor());
                tabla.addCell(String.valueOf(p.getPrecio()));
                tabla.addCell(String.valueOf(p.getStock()));

                totalPrecio += p.getPrecio();
                totalStock += p.getStock();
            }

            documento.add(tabla);
            documento.add(new com.itextpdf.text.Paragraph(" "));

            // --- TOTALES --- //
            com.itextpdf.text.Paragraph totales = new com.itextpdf.text.Paragraph(
                    "Total precio: Q" + totalPrecio + "\n"
                    + "Total stock: " + totalStock,
                    new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 12, com.itextpdf.text.Font.BOLD)
            );
            totales.setAlignment(com.itextpdf.text.Element.ALIGN_RIGHT);
            documento.add(totales);

            documento.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }//fin metodo imprimir

    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id_producto = Integer.parseInt(request.getParameter("id_producto"));
        int result = proDao.eliminar(id_producto);

        if (result > 0) {
            request.getSession().setAttribute("success", "Producto con ID " + id_producto + " eliminado!");
        } else {
            request.getSession().setAttribute("error", "No se puedo eliminar");
        }
        response.sendRedirect("ProductoControlador?accion=listar");
    }

    private void editar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id_producto = Integer.parseInt(request.getParameter("id_producto"));
        Producto obj = proDao.buscarPorId(id_producto);
        if (obj != null) {
            request.setAttribute("producto", obj);
            request.getRequestDispatcher(pagNuevo).forward(request, response);
        } else {
            request.getSession().setAttribute("error", "No se encontro un producto con ese ID " + id_producto);
            response.sendRedirect("ProductoControlador?accion=listar");
        }
    }

    private void guardar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Producto obj = new Producto();
        obj.setId_producto(Integer.parseInt(request.getParameter("id_producto")));
        obj.setNombre(request.getParameter("nombre"));
        obj.setCategoria(request.getParameter("categoria"));
        obj.setTalla(request.getParameter("talla"));
        obj.setColor(request.getParameter("color"));
        obj.setPrecio(Double.parseDouble(request.getParameter("precio")));
        obj.setStock(Integer.parseInt(request.getParameter("Stock")));

        int result;

        if (obj.getId_producto() == 0) {
            result = proDao.registrar(obj);
        } else {
            result = proDao.editar(obj);
        }

        if (result > 0) {
            request.getSession().setAttribute("success", "Guardado con exito");
            response.sendRedirect("ProductoControlador?accion=listar");
        } else {
            request.getSession().setAttribute("error", "No se pudo guardar datos");
            request.setAttribute("producto", obj);
            request.getRequestDispatcher(pagNuevo).forward(request, response);
        }
    }

    private void nuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("producto", new Producto());
        request.getRequestDispatcher(pagNuevo).forward(request, response);
    }

    protected void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.setAttribute("productos", proDao.ListarTodos());
        request.getRequestDispatcher(pagListar).forward(request, response);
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
