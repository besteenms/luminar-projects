
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">

<title>Flower Rates | Flora &amp; Co</title>

<style>
@import
	url('https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600;700&family=Playfair+Display:wght@500;600;700&display=swap')
	;

:root {
	--primary: #49264f;
	--secondary: #79429a;
	--accent: #d98ba9;
	--bg: #faf6f8;
	--text: #302438;
	--muted: #897e8d;
	--border: #eee5ee;
}

* {
	box-sizing: border-box;
}

body {
	margin: 0;
	font-family: 'DM Sans', Arial, sans-serif;
	background: var(--bg);
	color: var(--text);
}

.sidebar {
	position: fixed;
	inset: 0 auto 0 0;
	width: 230px;
	background: var(--primary);
	padding: 26px 16px;
	color: #fff;
	overflow: auto;
}

.logo {
	text-align: center;
	font: 700 27px 'Playfair Display', serif;
	margin: 8px 0;
}

.sub {
	text-align: center;
	color: #d9bfdc;
	font-size: 10px;
	letter-spacing: 2px;
	margin-bottom: 34px;
}

.sidebar h4 {
	font-size: 10px;
	letter-spacing: 1.5px;
	color: #c9aacd;
	margin: 20px 10px 10px;
}

.sidebar a {
	display: block;
	text-decoration: none;
	color: #eaddeb;
	padding: 11px 12px;
	border-radius: 8px;
	margin: 4px 0;
	font-size: 13px;
}

.sidebar a:hover, .sidebar a.active {
	background: var(--secondary);
	color: white;
}

.main {
	margin-left: 230px;
	padding: 32px;
	max-width: 1500px;
}

.top {
	display: flex;
	justify-content: space-between;
	align-items: center;
	margin-bottom: 24px;
}

h1, h2, h3 {
	font-family: 'Playfair Display', serif;
	color: var(--primary);
}

h1 {
	font-size: 30px;
	margin: 0;
}

.muted {
	color: var(--muted);
	font-size: 13px;
	margin-top: 7px;
}

.panel {
	background: #fff;
	border: 1px solid var(--border);
	border-radius: 14px;
	padding: 22px;
	box-shadow: 0 4px 18px #49264f0b;
	overflow-x: auto;
}

.btn {
	display: inline-block;
	border: 0;
	border-radius: 8px;
	padding: 10px 15px;
	text-decoration: none;
	font: 600 13px 'DM Sans', sans-serif;
	cursor: pointer;
}

.primary {
	background: var(--secondary);
	color: #fff;
}

.edit {
	background: #f6e8d9;
	color: #98652f;
}

.delete {
	background: #fbe8eb;
	color: #c34e60;
}

table {
	width: 100%;
	border-collapse: collapse;
	margin-top: 18px;
	font-size: 13px;
}

th, td {
	text-align: left;
	padding: 13px 11px;
	border-bottom: 1px solid var(--border);
}

th {
	background: #f4edf5;
	color: var(--primary);
}

tr:hover td {
	background: #fdfafd;
}

.form-grid {
	display: grid;
	grid-template-columns: repeat(2, minmax(0, 1fr));
	gap: 16px;
}

.field label {
	display: block;
	font-weight: 600;
	font-size: 13px;
	margin-bottom: 7px;
}

.field input, .field select {
	width: 100%;
	padding: 11px;
	border: 1px solid var(--border);
	border-radius: 8px;
	font: 14px 'DM Sans', sans-serif;
	background: #fff;
}

.actions {
	display: flex;
	gap: 10px;
	margin-top: 20px;
}

@media ( max-width : 850px) {
	.sidebar {
		width: 185px;
	}
	.main {
		margin-left: 185px;
		padding: 18px;
	}
	.form-grid {
		grid-template-columns: 1fr;
	}
}

@media ( max-width : 600px) {
	.sidebar {
		position: static;
		width: auto;
		height: auto;
	}
	.main {
		margin: 0;
	}
	.top {
		align-items: flex-start;
		gap: 10px;
		flex-direction: column;
	}
}
</style>
</head>

<body>

	<!-- SIDEBAR -->

	<div class="sidebar">

		<div class="logo">Flora &amp; Co</div>
		<div class="sub">BLOOM BUSINESS</div>

		<h4>MAIN MENU</h4>

		<a href="${pageContext.request.contextPath}/dashboard"> ✿
			Dashboard </a>

		<h4>MANAGEMENT</h4>

		<a href="${pageContext.request.contextPath}/customer-details/list">
			Customers </a> <a
			href="${pageContext.request.contextPath}/flower-details/list">
			Flowers </a> <a class="active"
			href="${pageContext.request.contextPath}/flower-rate-details/list">
			Flower Rates </a> <a
			href="${pageContext.request.contextPath}/flower-stock-details/list">
			Flower Stock </a> <a
			href="${pageContext.request.contextPath}/rate-history-details/list">
			Rate History </a> <a
			href="${pageContext.request.contextPath}/sales-details/list">
			Sales </a> <a
			href="${pageContext.request.contextPath}/sales-sub-items-details/list">
			Sales Items </a> <a
			href="${pageContext.request.contextPath}/payment-details/list">
			Payments </a>

	</div>


	<!-- MAIN CONTENT -->

	<div class="main">

		<!-- ADD / EDIT FORM -->

		<c:if test="${not empty flowerRate}">

			<div class="top">
				<div>
					<h1>Flower Rates</h1>
					<p class="muted">Add or update flower rate details.</p>
				</div>
			</div>

			<div class="panel">

				<c:choose>
					<c:when test="${flowerRate.flowerRateId != null}">
						<c:set var="formAction"
							value="${pageContext.request.contextPath}/flower-rate-details/update/${flowerRate.flowerRateId}" />
					</c:when>

					<c:otherwise>
						<c:set var="formAction"
							value="${pageContext.request.contextPath}/flower-rate-details/save" />
					</c:otherwise>
				</c:choose>

				<form method="post" action="${formAction}">

					<div class="form-grid">

						<div class="field">
							<label>Select Flower</label> <select name="flowers.flowerId"
								required>

								<option value="">-- Select Flower --</option>

								<c:forEach var="f" items="${flowers}">

									<option value="${f.flowerId}"
										${flowerRate.flowers.flowerId == f.flowerId ? 'selected' : ''}>

										${f.flowerName}</option>

								</c:forEach>

							</select>
						</div>


						<div class="field">
							<label>Rate Date</label> <input type="date" name="dateFlowerRate"
								value="${flowerRate.dateFlowerRate}" required>
						</div>


						<div class="field">
							<label>Flower Rate</label> <input type="number" step="0.01"
								name="flowerRate" value="${flowerRate.flowerRate}" required>
						</div>

					</div>


					<div class="actions">

						<button class="btn primary" type="submit">
							${flowerRate.flowerRateId != null ? 'Update Flower Rate' : 'Save Flower Rate'}
						</button>

						<a class="btn edit"
							href="${pageContext.request.contextPath}/flower-rate-details/list">
							Cancel </a>

					</div>

				</form>

			</div>

		</c:if>


		<!-- FLOWER RATE LIST -->

		<c:if test="${empty flowerRate}">

			<div class="top">

				<div>
					<h1>Flower Rates</h1>
					<p class="muted">Manage your flower rates.</p>
				</div>

				<a class="btn primary"
					href="${pageContext.request.contextPath}/flower-rate-details/add">
					+ Add Flower Rate </a>

			</div>


			<div class="panel">

				<table>

					<thead>
						<tr>
							<th>ID</th>
							<th>Flower Name</th>
							<th>Rate Date</th>
							<th>Flower Rate</th>
							<th>Actions</th>
						</tr>
					</thead>


					<tbody>

						<c:forEach var="item" items="${flowerRates}">

							<tr>

								<td>${item.flowerRateId}</td>

								<td>${item.flowers.flowerName}</td>

								<td>${item.dateFlowerRate}</td>

								<td>${item.flowerRate}</td>

								<td><a class="btn edit"
									href="${pageContext.request.contextPath}/flower-rate-details/edit/${item.flowerRateId}">
										Edit </a> <a class="btn delete"
									href="${pageContext.request.contextPath}/flower-rate-details/delete/${item.flowerRateId}"
									onclick="return confirm('Delete this record?')"> Delete </a></td>

							</tr>

						</c:forEach>

					</tbody>

				</table>

			</div>

		</c:if>

	</div>

</body>
</html>
