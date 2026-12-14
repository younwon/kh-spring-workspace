<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Web Project</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css">
</head>
<body>
    <header class="site-header">
        <div class="header-inner">
            <a href="${pageContext.request.contextPath}/" class="logo">DEV.BOARD</a>
            
            <nav class="gnb">
                <a href="#">홈</a>
                <a href="#">자유게시판</a>
                <a href="#">공지사항</a>
                <a href="#">마이페이지</a>
            </nav>

            <!-- 로그인 전 / 후 영역 (추후 JSTL c:choose 등으로 분기 처리) -->
            <div class="auth-menu">
                <a href="#" class="btn btn-outline">로그인</a>
                <a href="#" class="btn btn-primary">회원가입</a>
            </div>
        </div>
    </header>

    <main class="container">