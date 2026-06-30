package pkg_balanceo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet(name = "prueba_balanceo", urlPatterns = {"/"})
public class prueba_balanceo extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException{

        HttpSession session = request.getSession();
        Integer contador = (Integer) session.getAttribute("contador");
        if(contador == null) contador = 0;
        session.setAttribute("contador", ++contador);

        String instancia  = System.getenv("INSTANCE_NAME");
        if (instancia == null) instancia = "local";
        String sessionId = session.getId();
        String hora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'>");
        out.println("<title>Taller 3 - Balanceo</title><style>");
        out.println("body{font-family:Arial,sans-serif;background:#f0f2f5;display:flex;justify-content:center;align-items:center;min-height:100vh;margin:0}");
        out.println(".card{background:#fff;border-radius:10px;padding:32px 40px;box-shadow:0 4px 16px rgba(0,0,0,.12);min-width:380px}");
        out.println("h1{margin:0 0 24px;color:#2c3e50;font-size:1.4em}");
        out.println(".row{margin-bottom:18px}.label{font-size:.78em;color:#95a5a6;text-transform:uppercase;letter-spacing:.6px;margin-bottom:4px}");
        out.println(".value{font-size:1.05em;color:#2c3e50;font-weight:600}");
        out.println(".badge{display:inline-block;background:#2980b9;color:#fff;padding:5px 16px;border-radius:20px;font-size:1em}");
        out.println(".btn{display:inline-block;margin-top:20px;padding:10px 24px;background:#27ae60;color:#fff;border-radius:6px;text-decoration:none;font-size:.95em}");
        out.println("</style></head><body><div class='card'>");
        out.println("<h1>Taller 3 &mdash; Balanceo y Disponibilidad</h1>");
        out.println("<div class='row'><div class='label'>Instancia Payara</div><div class='value'><span class='badge'>" + escapeHtml(instancia) + "</span></div></div>");
        out.println("<div class='row'><div class='label'>Session ID</div><div class='value'>" + escapeHtml(sessionId) + "</div></div>");
        out.println("<div class='row'><div class='label'>Visitas en esta sesion</div><div class='value'>" + contador + "</div></div>");
        out.println("<div class='row'><div class='label'>Hora del servidor</div><div class='value'>" + hora + "</div></div>");
        out.println("<a class='btn' href=''>Recargar</a></div></body></html>");
    }

    private String escapeHtml(String s){
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");

    }



}
