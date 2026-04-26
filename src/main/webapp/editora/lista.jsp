<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page isELIgnored="false"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<html>
<head>
<title>Livraria Virtual</title>
</head>
<body>
	<div align="center">
		<h1>Gerenciamento de Editoras</h1>
		<h2>
			<a href="<c:url value='/' />">Menu Principal</a> &nbsp;&nbsp;&nbsp;
			<a href="<c:url value='/editoras/cadastro' />">Adicionar Nova Editora</a>
		</h2>
	</div>

	<div align="center">
		<table border="1">
			<caption>Lista de Editoras</caption>
			<tr>
				<th>ID</th>
				<th>CNPJ</th>
				<th>Nome</th>
				<th>Acoes</th>
			</tr>
			<c:forEach var="editora" items="${requestScope.listaEditoras}">
				<tr>
					<td>${editora.id}</td>
					<td>${editora.cnpj}</td>
					<td>${editora.nome}</td>
					<td><a href="<c:url value='/editoras/edicao?id=${editora.id}' />">Edicao</a>
						&nbsp;&nbsp;&nbsp;&nbsp; <a
						href="<c:url value='/editoras/remocao?id=${editora.id}' />"
						onclick="return confirm('Tem certeza de que deseja excluir este item?');">
							Remocao </a></td>
				</tr>
			</c:forEach>
		</table>
	</div>
</body>
</html>
