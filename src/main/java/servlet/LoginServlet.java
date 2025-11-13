package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Optional;

@WebServlet(value = "/login", urlPatterns = "/login.jsp")
public class LoginServlet extends HttpServlet {
    //Declaramos e inicializamos dos variables
    //de tipo String para usuario y el password
    final static String USERNAME = "admin";
    final static String PASSWORD = "12345";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        //Obtenemos la cookie
        Cookie[] cookies = req.getCookies() != null ? req.getCookies() : new Cookie[0];
        Optional<String> cookieOptinal = Arrays.stream(cookies)
                .filter(c -> "username".equals(c.getName()))
                //Convertimos la cookie a String
                .map(Cookie::getValue)
                .findAny();
        //Creamos una condicional preguntando si en la variable
        //OptionalCookie existe informacion, si no existe lo que va hacer
        //es regresar al login para que vuelva a loguearse
        if (cookieOptinal.isPresent()) {
            resp.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = resp.getWriter()) {
                resp.setContentType("text/html;charset=UTF-8");
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<title> Login " + cookieOptinal.get() + "</title>");
                out.println("</head>");
                out.println("<body>");
                out.println("<h1>Bienvenido a mi sistema</h1>");
                out.println("<h3>Login exitoso" + cookieOptinal.get() + " has iniciado sesion con exito</h3>");
                out.println("</body>");
                out.println("</html>");
            }
        } else {
            getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //Creamos las variables para procesar la informacion del formulario
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        //Implementamos una condicional para saber si el nombre del usuario y contraseña
        //es igual a la informacion que tenemos guardada
        if (username.equals(USERNAME) && password.equals(PASSWORD)) {
            resp.setContentType("text/html;charset=UTF-8");
            Cookie cookie = new Cookie("username", username);
            //Añadimos la cookie
            resp.addCookie(cookie);
            PrintWriter out = resp.getWriter();
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Login Exitoso</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Acceso Denegado</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
