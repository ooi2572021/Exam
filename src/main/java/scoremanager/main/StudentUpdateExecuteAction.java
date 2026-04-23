package scoremanager.main;

import java.util.HashMap;
import java.util.Map;

import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentUpdateExecuteAction extends Action {

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

		// ローカル変数の指定 1
		HttpSession session = req.getSession(); // セッション
		Teacher teacher = (Teacher)session.getAttribute("user");
		
		int ent_year = 0; // 入学年度
		String student_no = ""; // 学生番号
		String student_name = ""; // 氏名
		String class_num = ""; // クラス番号
		String is_attend_str = ""; // 在学フラグ（文字列）
		boolean is_attend = false; // 在学フラグ（boolean）
		
		StudentDao studentDao = new StudentDao();
		Map<String, String> errors = new HashMap<>(); // エラーメッセージ

		// リクエストパラメーターの取得 2
		ent_year = Integer.parseInt(req.getParameter("ent_year"));
		student_no = req.getParameter("no");
		student_name = req.getParameter("name");
		class_num = req.getParameter("class_num");
		is_attend_str = req.getParameter("is_attend"); // チェックボックスの値を取得

		// ビジネスロジック 4
		// 在学チェックボックスがONの場合、値が入ってくる（null以外ならtrue）
		if (is_attend_str != null) {
			is_attend = true;
		}

		// 入力チェック（氏名が空の場合など）
		if (student_name == null || student_name.isEmpty()) {
			errors.put("name", "氏名を入力してください");
		}

		if (errors.isEmpty()) {
			// 更新用のStudentインスタンスを作成
			Student student = new Student();
			student.setStudentNo(student_no);
			student.setStudentName(student_name);
			student.setEntYear(ent_year);
			student.setClassNum(class_num);
			student.setAttend(is_attend); // 画面で選択された状態をセット
			student.setSchool(teacher.getSchool());

			// DBを更新 (saveメソッドがupdate文を実行する仕様)
			studentDao.save(student);
		}

		// JSPへフォワード 7
		if (errors.isEmpty()) {
			// エラーがなければ更新完了画面へ（または一覧へリダイレクト）
			req.getRequestDispatcher("student_update_done.jsp").forward(req, res);
		} else {
			// エラーがある場合は元の変更画面に戻す
			// 画面表示に必要なデータをセットし直す
			req.setAttribute("errors", errors);
			req.setAttribute("ent_year", ent_year);
			req.setAttribute("student_no", student_no);
			req.setAttribute("student_name", student_name);
			req.setAttribute("class_num", class_num);
			req.setAttribute("is_attend", is_attend);
			
			// 表示用Actionを再度呼び出すか、JSPに直接フォワード
			req.getRequestDispatcher("student_update.jsp").forward(req, res);
		}
	}
}