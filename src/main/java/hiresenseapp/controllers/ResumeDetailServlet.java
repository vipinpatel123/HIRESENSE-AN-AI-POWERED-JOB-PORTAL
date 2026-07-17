package hiresenseapp.controllers;

import java.io.IOException;
import java.util.List;

import hiresenseapp.dao.ResumeAnalysisLogDAO;
import hiresenseapp.pojo.ResumeAnalysisLogsPojo;
import hiresenseapp.utils.AffindaAPI;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class ResumeDetailServlet extends HttpServlet {
    @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            int userId = Integer.parseInt(req.getParameter("userId"));
            List<ResumeAnalysisLogsPojo> logs = ResumeAnalysisLogDAO.getLogsByUser(userId);
            if (logs.isEmpty()) {
                req.setAttribute("error", "No analysis found for this user.");
            } else {
                ResumeAnalysisLogsPojo latest = logs.get(0);
                String resultJson = latest. getJsonResult();
                req.setAttribute("summary", AffindaAPI.extractSummary(resultJson));
                req.setAttribute("skillsList", AffindaAPI.extractSkills(resultJson));
                req.setAttribute("personalDetails", AffindaAPI.extractPersonalDetails(resultJson));
                req.setAttribute("education", AffindaAPI.extractEducation(resultJson));
                req.setAttribute("workExperience", AffindaAPI.extractWorkExperience(resultJson));

            }
            req.getRequestDispatcher("resumeDetails.jsp").forward(req, res);
        } catch (Exception e) {
            throw new ServletException("Error fetching resume details", e);
        }
    }
}