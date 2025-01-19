<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
        <h2>Product Data</h2>
        ${product}
        <br>
        Product Id: ${product.id}<br>
        Product Name : ${product.name}<br>
        Product Price : ${product.price}<br>
        <a href="/">Go to Home</a>
</body>
</html>