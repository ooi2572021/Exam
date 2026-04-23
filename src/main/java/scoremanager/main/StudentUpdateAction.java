package scoremanager.main;

import java.util.List;

import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentUpdateAction extends Action {

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

		HttpSession session = req.getSession(); // セッション
		Teacher teacher = (Teacher)session.getAttribute("user");

		String student_no=req.getParameter("no");
		StudentDao sDao=new StudentDao();
		ClassNumDao cNumDao=new ClassNumDao();
		Student student=sDao.get(student_no);
		
		List<String> list=cNumDao.filter(teacher.getSchool());
		if (student != null) {
			req.setAttribute("ent_year",student.getEntYear());
			req.setAttribute("student_no",student.getStudentNo());
			req.setAttribute("student_name", student.getStudentName());
			req.setAttribute("class_num", student.getClassNum());
			req.setAttribute("is_attend", student.isAttend());
		}

		// リクエストにデータをセット
		req.setAttribute("class_num_set", list);

		// JSPへフォワード
		req.getRequestDispatcher("student_update.jsp").forward(req, res);
	}

}
