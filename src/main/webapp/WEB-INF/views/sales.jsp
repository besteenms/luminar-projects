
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Sales | Flora &amp; Co</title>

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
	color: white;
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
	background: white;
	border: 1px solid var(--border);
	border-radius: 14px;
	padding: 22px;
	box-shadow: 0 4px 18px #49264f0b;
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
	color: white;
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
	background: white;
}

.actions {
	display: flex;
	gap: 10px;
	margin-top: 20px;
}

@media ( max-width :850px) {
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

@media ( max-width :600px) {
	.sidebar {
		position: static;
		width: auto;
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

	<div class="sidebar">

		<div class="logo">Flora &amp; Co</div>
		<div class="sub">BLOOM BUSINESS</div>

		<h4>MAIN MENU</h4>
		<a href="${pageContext.request.contextPath}/dashboard">✿ Dashboard</a>

		<h4>MANAGEMENT</h4>
		<a href="${pageContext.request.contextPath}/customer-details/list">Customers</a>
		<a href="${pageContext.request.contextPath}/flower-details/list">Flowers</a>
		<a href="${pageContext.request.contextPath}/flower-rate-details/list">Flower
			Rates</a> <a
			href="${pageContext.request.contextPath}/flower-stock-details/list">Flower
			Stock</a> <a
			href="${pageContext.request.contextPath}/rate-history-details/list">Rate
			History</a> <a class="active"
			href="${pageContext.request.contextPath}/sales-details/list">Sales</a>
		<a
			href="${pageContext.request.contextPath}/sales-sub-items-details/list">Sales
			Items</a> <a
			href="${pageContext.request.contextPath}/payment-details/list">Payments</a>

	</div>

	<div class="main">

		<c:choose>

			<%-- ADD OR EDIT SALE --%>
			<c:when test="${sale != null}">

				<div class="top">
					<div>
						<h1>Sales</h1>
						<p class="muted">Add or update sale details.</p>
					</div>
				</div>

				<div class="panel">

					<form method="post"
						action="${pageContext.request.contextPath}/sales-details/${sale.saleId != null ? 'update' : 'save'}${sale.saleId != null ? '/' : ''}${sale.saleId != null ? sale.saleId : ''}">

						<div class="form-grid">

							<div class="field">
								<label>Select Customer</label> <select
									name="customers.customerId" required>
									<option value="">-- Select Customer --</option>

									<c:forEach var="customer" items="${customers}">
										<option value="${customer.customerId}"
											${sale.customers != null && sale.customers.customerId == customer.customerId ? 'selected' : ''}>
											${customer.customerName}</option>
									</c:forEach>

								</select>
							</div>

							<div class="field">
								<label>Bill Number</label> <input type="number" name="billNo"
									value="${sale.billNo}" min="1" required>
							</div>

							<div class="field">
								<label>Sale Date</label>

								<fmt:formatDate value="${sale.saleDate}" pattern="yyyy-MM-dd"
									var="formattedSaleDate" />

								<input type="date" name="saleDate" value="${formattedSaleDate}"
									required>
							</div>

							<div class="field">
								<label>Total Amount</label> <input type="number"
									name="saleTotalAmount" value="${sale.saleTotalAmount}" min="0"
									step="1" required>
							</div>

						</div>

						<div class="actions">

							<button class="btn primary" type="submit">${sale.saleId != null ? 'Update Sale' : 'Save Sale'}
							</button>

							<a class="btn edit"
								href="${pageContext.request.contextPath}/sales-details/list">
								Cancel </a>

						</div>

					</form>

				</div>

			</c:when>

			<%-- SALES LIST --%>
			<c:otherwise>

				<div class="top">

					<div>
						<h1>Sales</h1>
						<p class="muted">Manage your flower shop sales.</p>
					</div>

					<a class="btn primary"
						href="${pageContext.request.contextPath}/sales-details/add"> +
						Add Sale </a>

				</div>

				<div class="panel">

					<table>

						<thead>
							<tr>
								<th>Sale ID</th>
								<th>Customer Name</th>
								<th>Bill Number</th>
								<th>Sale Date</th>
								<th>Total Amount</th>
								<th>Actions</th>
							</tr>
						</thead>

						<tbody>

							<c:forEach var="item" items="${sales}">

								<tr>

									<td>${item.saleId}</td>

									<td>${item.customers.customerName}</td>

									<td>${item.billNo}</td>

									<td><fmt:formatDate value="${item.saleDate}"
											pattern="dd-MM-yyyy" /></td>

									<td>${item.saleTotalAmount}</td>

									<td><a class="btn edit"
										href="${pageContext.request.contextPath}/sales-details/edit/${item.saleId}">
											Edit </a> <a class="btn delete"
										href="${pageContext.request.contextPath}/sales-details/delete/${item.saleId}"
										onclick="return confirm('Delete this sale record?')">
											Delete </a></td>

								</tr>

							</c:forEach>

							<c:if test="${empty sales}">
								<tr>
									<td colspan="6" style="text-align: center;">No sales
										records found.</td>
								</tr>
							</c:if>

						</tbody>

					</table>

				</div>

			</c:otherwise>

		</c:choose>

	</div>

</body>
</html>
