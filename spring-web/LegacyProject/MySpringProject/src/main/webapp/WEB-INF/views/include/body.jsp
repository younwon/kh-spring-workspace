<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<section class="hero">
    <h1>웹 프로젝트 연습 공간</h1>
    <p>Servlet &amp; JSP 기반으로 회원 관리, 게시판 CRUD, 댓글 기능을 직접 구현해보세요.</p>
    <a href="#" class="btn btn-outline" style="background: #fff; color: #1e3a8a; border: none;">게시판 바로가기</a>
</section>

<section>
    <div class="section-header">
        <h2>최근 게시글</h2>
        <a href="#" style="font-size: 0.9rem; color: #2563eb; font-weight: 600;">전체보기 &rarr;</a>
    </div>

    <div class="card-grid">
        <a href="#" class="card">
            <span class="card-tag">공지</span>
            <h3>프로젝트 기본 세팅 완료 안내</h3>
            <p>Tomcat 연결 및 JSP 인클루드 구조가 정상적으로 적용되었습니다.</p>
            <p>${pageContext.request.contextPath}</p>
        </a>

        <a href="#" class="card">
            <span class="card-tag">자유</span>
            <h3>게시판 CRUD 구현 체크리스트</h3>
            <p>목록 조회, 상세 보기, 글쓰기, 수정, 삭제 기능을 순서대로 연결해 보세요.</p>
        </a>

        <a href="#" class="card">
            <span class="card-tag">질문</span>
            <h3>세션 기반 로그인 처리 구조</h3>
            <p>HttpSession을 활용하여 헤더의 로그인/로그아웃 버튼을 분기할 수 있습니다.</p>
        </a>
    </div>
</section>