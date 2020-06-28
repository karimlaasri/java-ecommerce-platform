<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
          <%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
    <%@page import="web.Servlet"%>
    
        <%@ page import="entites.Produit" %>
        <%@ page import="entites.Commande" %>
        <%@ page import="entites.Client" %>
        <%@ page import="dao.ClientImp"%>
        

<!DOCTYPE html>
<html lang="en">
<head>
	<title>Contact V1</title>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
<!--===============================================================================================-->
	<link rel="icon" type="image/png" href="images5/icons/favicon.ico"/>
<!--===============================================================================================-->
	<link rel="stylesheet" type="text/css" href="vendor5/bootstrap/css/bootstrap.min.css">
<!--===============================================================================================-->
	<link rel="stylesheet" type="text/css" href="fonts5/font-awesome-4.7.0/css/font-awesome.min.css">
<!--===============================================================================================-->
	<link rel="stylesheet" type="text/css" href="vendor5/animate/animate.css">
<!--===============================================================================================-->
	<link rel="stylesheet" type="text/css" href="vendor5/css-hamburgers/hamburgers.min.css">
<!--===============================================================================================-->
	<link rel="stylesheet" type="text/css" href="vendor5/select2/select2.min.css">
<!--===============================================================================================-->
	<link rel="stylesheet" type="text/css" href="css5/util.css">
	<link rel="stylesheet" type="text/css" href="css5/main.css">
<!--===============================================================================================-->
</head>
<body>

	<div class="contact1">
		<div class="container-contact1">
			<div class="contact1-pic js-tilt" data-tilt>
				<img src="img/product-img/ClientP.png" alt="IMG">
			</div>

			<form class="contact1-form validate-form" method ="post" action ="edit_client">
				<span class="contact1-form-title">
					Modifier Client
				</span>
				
				
				
				<div class="wrap-input1 validate-input" >
					<input class="input1" type=hidden name="id_client" value="${client.id_client}">
					<span class="shadow-input1"></span>
					
				</div>
					
				<div class="wrap-input1 validate-input" >
					<input class="input1" type="text" name="nomCl" value="${client.nomCl}">
					<span class="shadow-input1"></span>
				</div>
				
				
				<div class="wrap-input1 validate-input" >
					<input class="input1" type="text" name="prenomCl" value="${client.prenomCl}">
					<span class="shadow-input1"></span>
				</div>
				
			
				<div class="wrap-input1 validate-input" >
					<input class="input1" type="text" name="emailCl" value="${client.emailCl}">
					<span class="shadow-input1"></span>
				</div>
				
				<div class="wrap-input1 validate-input" >
					<input class="input1" type="text" name="mdpCl" value="${client.mdpCl}">
					<span class="shadow-input1"></span>
				</div>
				<div class="wrap-input1 validate-input">
					<input class="input1" type="text" name="adrCl"
						value="${client.adrCl}"> <span class="shadow-input1"></span>
				</div>



				<div class="container-contact1-form-btn">
					<button class="contact1-form-btn">
						<span>
							Sauvegarder
							<i class="fa fa-long-arrow-right" aria-hidden="true"></i>
						</span>
					</button>
				</div>
			</form>
		</div>
				</div>
		
	



	


<!--===============================================================================================-->
	<script src="vendor5/jquery/jquery-3.2.1.min.js"></script>
<!--===============================================================================================-->
	<script src="vendor5/bootstrap/js/popper.js"></script>
	<script src="vendor5/bootstrap/js/bootstrap.min.js"></script>
<!--===============================================================================================-->
	<script src="vendor5/select2/select2.min.js"></script>
<!--===============================================================================================-->
	<script src="vendor5/tilt/tilt.jquery.min.js"></script>
	<script >
		$('.js-tilt').tilt({
			scale: 1.1
		})
	</script>

<!-- Global site tag (gtag.js) - Google Analytics -->
<script async src="https://www.googletagmanager.com/gtag/js?id=UA-23581568-13"></script>
<script>
  window.dataLayer = window.dataLayer || [];
  function gtag(){dataLayer.push(arguments);}
  gtag('js', new Date());

  gtag('config', 'UA-23581568-13');
</script>

<!--===============================================================================================-->
	<script src="js5/main.js"></script>

</body>
</html>
