<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<c:import url="/common/base.jsp" >
	<c:param name="title">
		得点管理システム
	</c:param>

	<c:param name="content">
		<section>
			<%-- ① 画面タイトル --%>
			<h2 class="h3 mb-3 fw-normal bg-secondary bg-opacity-10 py-2 px-4">学生情報変更</h2>
			
			<form action="StudentUpdateExecute.action" method="post">
				<div class="mx-3">
					<%-- ②③ 入学年度 --%>
					<div class="mb-3">
						<label class="form-label">入学年度</label>
						<%-- Actionの setAttribute("ent_year", ...) に対応 --%>
						<div class="ps-2 py-1">${ent_year}</div>
						<input type="hidden" name="ent_year" value="${ent_year}">
					</div>

					<%-- ④⑤ 学生番号 --%>
					<div class="mb-3">
						<label class="form-label">学生番号</label>
						<%-- Actionの setAttribute("student_no", ...) に対応 --%>
						<div class="ps-2 py-1">${student_no}</div>
						<%-- 
						  設計書のname属性は "no" ですが、ActionがgetParameter("student_no")で
						  受け取る設定になっている場合はここを "student_no" にしてください。
						--%>
						<input type="hidden" name="no" value="${student_no}">
					</div>

					<%-- ⑥⑦ 氏名 --%>
					<div class="mb-3">
						<label class="form-label" for="name">氏名</label>
						<%-- Actionの setAttribute("student_name", ...) に対応 --%>
						<input class="form-control" type="text" id="name" name="name" 
							   value="${student_name}" placeholder="氏名を入力してください" required maxlength="10" />
						<c:if test="${not empty errors.get('name')}">
							<div class="text-danger small mt-1">${errors.get("name")}</div>
						</c:if>
					</div>

					<%-- ⑧⑨ クラス --%>
					<div class="mb-3">
						<label class="form-label" for="class_num">クラス</label>
						<select class="form-select" id="class_num" name="class_num" style="width: 120px;">
							<c:forEach var="num" items="${class_num_set}">
								<%-- Actionの setAttribute("class_num", ...) に対応 --%>
								<option value="${num}" <c:if test="${num == class_num}">selected</c:if>>${num}</option>
							</c:forEach>
						</select>
					</div>

					<%-- ⑩⑪ 在学中 --%>
					<div class="form-check mb-4">
						<%-- Actionの setAttribute("is_attend", ...) に対応 --%>
						<input class="form-check-input" type="checkbox" id="is_attend" name="is_attend" value="t"
							   <c:if test="${is_attend}">checked</c:if> />
						<label class="form-check-label" for="is_attend">在学中</label>
					</div>

					<%-- ⑫ 変更ボタン --%>
					<div class="mt-3">
						<button type="submit" class="btn btn-primary" name="login">変更</button>
					</div>
				</div>
			</form>

			<%-- ⑬ 戻るリンク --%>
			<div class="mt-4 mx-3">
				<a href="StudentList.action">戻る</a>
			</div>
		</section>
	</c:param>
</c:import>