<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<h1><%= "Hello World!" %>
</h1>
<br/>
<a href="hello-servlet">Hello Servlet</a>
<p>Truy cập đường link sau với method POST trong postman để test</p>
<p>http://localhost:8080/api/bank/withdraw</p>

<p>Test rút tiền thành công</p>
<p>{
    "withdrawAmount": 100000
    }</p>
<p>Test nếu rút số tiền ko phải bội số của 10k thì sẽ báo lỗi 400</p>
<p>{
    "withdrawAmount": 55000
    }</p>
<p>Test nếu rút số tiền nhỏ hơn 50k thì sẽ báo lỗi 400</p>
<p>{
    "withdrawAmount": 20000
    }</p>
<p>Test cố tình truyền số âm hoặc null</p>
<p>{
    "withdrawAmount": -50000
    }</p>
<p>{
    "withdrawAmount": null
    }</p>
</body>
</html>