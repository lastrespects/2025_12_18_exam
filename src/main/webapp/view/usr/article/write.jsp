<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<form action="/usr/article/write"> 
	<table>
		<tr>
			<th>제목</th>
			<td><input  type = "text" name = "title"/></td>
		</tr>
		<tr>
			<th>내용</th>
			<td><input type = "text" name = "content"/></td>
		</tr>
		
	</table>
	<button>작성하기</button>
</form>