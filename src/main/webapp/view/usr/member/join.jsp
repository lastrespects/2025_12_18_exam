<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<form action="/usr/member/join" > 
	<table>
		<tr>
			<th>회원가입</th>
		</tr>
		<tr>
			<th>아이디</th>
			<td><input  type = "text" name = "loginId"/></td>
		</tr>
		<tr>
			<th>비밀번호</th>
			<td><input type = "text" name = "loginPw"/></td>
		</tr>
		<tr>
			<th>비밀번호 확인</th>
			<td><input type = "text" name = "loginPwChk"/></td>
		</tr>
		<tr>
			<th>이름</th>
			<td><input type = "text" name = "name"/></td>
		</tr>
		</table>
		<button>회원가입하기</button>
</form>