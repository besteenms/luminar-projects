<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Flora & Co. | Dashboard</title>

<link
	href="https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600;700;800&family=Playfair+Display:wght@600;700&display=swap"
	rel="stylesheet">

<style>
:root {
	--primary: #6A1B9A;
	--secondary: #AB47BC;
	--accent: #E1BEE7;
	--bg: #FAF4FC;
	--text: #35243B;
	--muted: #805B8A;
	--border: #EAD9EF;
}

* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
}

body {
	font-family: 'DM Sans', sans-serif;
	background: var(--bg);
	color: var(--text);
}

/* Header */
.header {
	background: #FFFFFF;
	padding: 20px 6%;
	display: flex;
	justify-content: space-between;
	align-items: center;
	box-shadow: 0 3px 15px rgba(106, 27, 154, 0.07);
}

.logo {
	font-family: 'Playfair Display', serif;
	font-size: 28px;
	font-weight: 700;
	color: var(--primary);
}

.admin {
	background: #F0DDF5;
	color: var(--primary);
	padding: 9px 18px;
	border-radius: 25px;
	font-size: 13px;
	font-weight: 700;
}

/* Main container */
.container {
	width: 88%;
	max-width: 1250px;
	margin: 35px auto;
}

/* Welcome section */
.welcome {
	background: linear-gradient(120deg, #6A1B9A, #AB47BC);
	padding: 38px;
	border-radius: 20px;
	color: #FFFFFF;
	margin-bottom: 35px;
	box-shadow: 0 8px 25px rgba(106, 27, 154, 0.16);
}

.welcome h1 {
	font-family: 'Playfair Display', serif;
	font-size: 32px;
	margin-bottom: 10px;
}

.welcome p {
	color: #F5E5FA;
	font-size: 15px;
}

.welcome-icon {
	font-size: 40px;
	margin-top: 12px;
}

/* Quick Actions */
.section-title {
	font-family: 'Playfair Display', serif;
	font-size: 25px;
	color: var(--primary);
	margin-bottom: 22px;
}

.actions {
	display: grid;
	grid-template-columns: repeat(4, 1fr);
	gap: 22px;
}

.action-card {
	background: #FFFFFF;
	border: 1px solid var(--border);
	border-radius: 17px;
	padding: 25px 20px;
	text-decoration: none;
	color: var(--text);
	transition: 0.3s ease;
	box-shadow: 0 4px 15px rgba(106, 27, 154, 0.04);
}

.action-card:hover {
	transform: translateY(-6px);
	box-shadow: 0 10px 25px rgba(106, 27, 154, 0.13);
	border-color: var(--secondary);
}

.action-icon {
	width: 48px;
	height: 48px;
	display: flex;
	justify-content: center;
	align-items: center;
	border-radius: 13px;
	font-size: 23px;
	margin-bottom: 17px;
}

.action-card h3 {
	font-size: 16px;
	font-weight: 700;
	margin-bottom: 7px;
	color: var(--primary);
}

.action-card p {
	font-size: 12px;
	color: var(--muted);
}

/* Action icon colours */
.pink {
	background: #FCE4EC;
}

.green {
	background: #E5F2E8;
}

.purple {
	background: #E1BEE7;
}

.blue {
	background: #E3EAF8;
}

.yellow {
	background: #FFF1D5;
}

.red {
	background: #FBE4E4;
}

.mint {
	background: #DDF3EB;
}

.lavender {
	background: #EEE1F5;
}

/* Footer */
.footer {
	text-align: center;
	padding: 25px;
	margin-top: 45px;
	color: var(--muted);
	font-size: 13px;
	border-top: 1px solid var(--border);
}

/* Responsive design */
@media ( max-width : 900px) {
	.actions {
		grid-template-columns: repeat(2, 1fr);
	}
}

@media ( max-width : 550px) {
	.container {
		width: 92%;
	}
	.actions {
		grid-template-columns: 1fr;
	}
	.welcome {
		padding: 25px;
	}
	.welcome h1 {
		font-size: 25px;
	}
	.logo {
		font-size: 23px;
	}
}
</style>
</head>

<body>

	<!-- Header -->
	<header class="header">
		<div class="logo">Flora & Co.</div>
		<div class="admin">Administrator</div>
	</header>

	<!-- Main Content -->
	<div class="container">

		<!-- Welcome -->
		<section class="welcome">
			<h1>Welcome to Flora & Co. 💐</h1>
			<div class="welcome-icon"></div>
		</section>

		<!-- Quick Actions -->
		<p>Manage your flower shop with ease.</p>

		<div class="actions">

			<a href="${pageContext.request.contextPath}/customer-details/list"
				class="action-card">
				<div class="action-icon pink">👥</div>
				<h3>Customers</h3>
				<p>Manage customer details</p>
			</a> <a href="${pageContext.request.contextPath}/flower-details/list"
				class="action-card">
				<div class="action-icon green">🌷</div>
				<h3>Flowers</h3>
				<p>Manage flower information</p>
			</a> <a
				href="${pageContext.request.contextPath}/flower-rate-details/list"
				class="action-card">
				<div class="action-icon purple">💰</div>
				<h3>Flower Rates</h3>
				<p>Manage flower prices</p>
			</a> <a
				href="${pageContext.request.contextPath}/flower-stock-details/list"
				class="action-card">
				<div class="action-icon blue">📦</div>
				<h3>Flower Stock</h3>
				<p>Manage available stock</p>
			</a> <a
				href="${pageContext.request.contextPath}/rate-history-details/list"
				class="action-card">
				<div class="action-icon yellow">📈</div>
				<h3>Rate History</h3>
				<p>View previous rate changes</p>
			</a> <a href="${pageContext.request.contextPath}/sales-details/list"
				class="action-card">
				<div class="action-icon red">🧾</div>
				<h3>Sales</h3>
				<p>Manage sales records</p>
			</a> <a
				href="${pageContext.request.contextPath}/sales-sub-items-details/list"
				class="action-card">
				<div class="action-icon mint">🛒</div>
				<h3>Sales Items</h3>
				<p>Manage individual sale items</p>
			</a> <a href="${pageContext.request.contextPath}/payment-details/list"
				class="action-card">
				<div class="action-icon lavender">💳</div>
				<h3>Payments</h3>
				<p>Manage payment details</p>
			</a>

		</div>

	</div>

	<!-- Footer -->
	<footer class="footer"> © 2026 Flora & Co. | Bloom Business </footer>

</body>
</html>
