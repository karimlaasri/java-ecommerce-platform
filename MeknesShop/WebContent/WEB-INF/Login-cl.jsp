<%@page import="web.Servlet" %> 
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>    
<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    	<link href="img/ico.png" rel="shortcut icon"/>
    
    <title>Meknès Shop|connexion</title>

    <!-- Font Icon -->
    <link rel="stylesheet" href="fonts1/material-icon/css/material-design-iconic-font.min.css">

    <!-- Main css -->
    <link rel="stylesheet" href="css1/style.css">
</head>
<body>

    <div class="main">

       

        <!-- Sing in  Form -->
        <section class="sign-in">
            <div class="container">
                <div class="signin-content">
                    <div class="signin-image">
                        <figure><img src="images/signin-image.jpg" alt="sing up image"></figure>
                        <a href="creecompte" class="signup-image-link">Crée un compte</a>
                    </div>

                    <div class="signin-form">
                        <h2 class="form-title">Se connecter</h2>
                        <form class="register-form" id="login-form" action="login" method="POST">
                            <div class="form-group">
                                <label for="your_name"><i class="zmdi zmdi-account material-icons-name"></i></label>
                                <input type="text" name="nomCl" placeholder="Votre Nom"/>
                            </div>
                            <div class="form-group">
                                <label for="your_pass"><i class="zmdi zmdi-lock"></i></label>
                                <input type="password" name="pass"  placeholder="Mot de passe"/>
                            </div>
                            
                           
							<c:if test="${succes != null }">
								<div  class="alert alert-success" role="alert">
									<c:out value=" ${succes} "></c:out>
								</div>
							</c:if>
							<c:if test="${erreur != null }">
								<div  class="alert alert-danger" role="alert">
									<c:out value=" ${erreur} "></c:out>
								</div>
							</c:if>
							
											
							
							<div class="form-group">
                                <input type="checkbox" name="remember-me" id="ckb1" class="agree-term" />
                                <label for="ckb1" class="label-agree-term"><span><span></span></span>Se souvenir de moi</label>
                            </div>
                            <div class="form-group form-button">
                                <input type="submit" name="signin" id="signin" class="form-submit" value="Connexion"/>
                            </div>
                        </form>
                       
                </div>
            </div>
        </section>

    </div>

    <!-- JS -->
    <script src="vendor/jquery/jquery.min.js"></script>
    <script src="js1/main.js"></script>
</body><!-- This templates was made by Colorlib (https://colorlib.com) -->
</html>