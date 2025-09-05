package vn.iotstar.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import vn.iotstar.Constant;
import vn.iotstar.model.Category;
import vn.iotstar.service.CategoryService;
import vn.iotstar.service.CategoryServiceImpl;

@WebServlet(urlPatterns = { "/admin/category/add" })
@MultipartConfig(
    fileSizeThreshold = 1 * 1024 * 1024, // 1MB
    maxFileSize       = 10 * 1024 * 1024, // 10MB
    maxRequestSize    = 20 * 1024 * 1024  // 20MB
)
public class CategoryAddController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final CategoryService cateService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = req.getRequestDispatcher("/views/category/add-category.jsp");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html");

        String name = req.getParameter("name"); 
        if (name == null) {
            Part namePart = req.getPart("name");
            if (namePart != null) {
                name = new String(namePart.getInputStream().readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
            }
        }

        Category category = new Category(0, null, null);
        try {
            category.getClass().getMethod("setCatename", String.class);
            category.setCatename(name);
        } catch (NoSuchMethodException e) {}
        Part filePart = req.getPart("icon");
        if (filePart != null && filePart.getSize() > 0) {
            String submitted = Paths.get(filePart.getSubmittedFileName()).getFileName().toString(); // tránh path độc hại
            String ext = "";
            int dot = submitted.lastIndexOf('.');
            if (dot >= 0 && dot < submitted.length() - 1) {
                ext = submitted.substring(dot + 1);
            }
            String fileName = System.currentTimeMillis() + (ext.isEmpty() ? "" : "." + ext);

            File dir = new File(Constant.DIR, "category");
            if (!dir.exists()) dir.mkdirs();

            File dest = new File(dir, fileName);
            filePart.write(dest.getAbsolutePath());

            category.setIcon("category/" + fileName);
        }

        cateService.insert(category);
        resp.sendRedirect(req.getContextPath() + "/admin/category/list");
    }
}
