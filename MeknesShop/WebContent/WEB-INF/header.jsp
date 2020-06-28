<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
      <%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
    <%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
    <%@page import="web.Servlet"%>
            <%@ page import="entites.Wishlist" %>
        <%@ page import="dao.WishlistImp"%>
        <%@ page import="entites.Produit" %>
        <%@ page import="dao.ProduitImp" %>
        
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<header class="header_area">
        <div class="classy-nav-container breakpoint-off d-flex align-items-center justify-content-between">
            <!-- Classy Menu -->
            <nav class="classy-navbar" id="essenceNav">
                <!-- Logo -->
                <a  class="nav-brand" href="Acceuil"><img  src="img/core-img/logo113.jpg" alt=""></a>
                <!-- Navbar Toggler -->
                <div class="classy-navbar-toggler">
                    <span class="navbarToggler"><span></span><span></span><span></span></span>
                </div>
                <!-- Menu -->
                <div class="classy-menu">
                    <!-- close btn -->
                    <div class="classycloseIcon">
                        <div class="cross-wrap"><span class="top"></span><span class="bottom"></span></div>
                    </div>
                    <!-- Nav Start -->
                    
                    <div class="classynav">
                        <ul>
                           <li><a href="Acceuil">Acceuil</a></li>
                            <li><a href="Smartphones">Boutique</a></li>
                            <li><a  href="#">Catégorie</a>
                            
                            
                                <ul class="dropdown">
                                
                                             <li><a href="Smartphones">Smartphones</a></li>
                                            <li><a href="SmartTv">Smart Tv</a></li>                    
                                            <li><a href="CamPro">Caméra Pro</a></li>
                                            <li><a href="Pc">Pc Portable</a></li>
                                            <li><a href="PcB">Pc bureautique</a></li>
                                            <li><a href="Accesoires">Accesoires</a></li>
                                            <li><a href="AudioC">Casque Audio</a></li>
                                            <li><a href="ConsoleJ">Console de jeux</a></li>
                                            <li><a href="Project">Projecteurs video</a></li>
                                    
                                </ul>
                            </li>
                             <li><a  href="#" >Pages</a>
                                <ul class="dropdown">
                                
                                    <li><a href="commande">Commande</a></li>
                                    <li><a href="contact">Contact</a></li>
                                    
                                </ul>
                            </li>
                        </ul>
                    </div>
                   
                   
                      
                    <!-- Nav End -->
                </div>
            </nav>

            <!-- Header Meta Data -->
			<div class="header-meta d-flex clearfix justify-content-end ">
				<!-- Search Area -->
				<div class="search-area">
					<form method="Post" action="ChercherProduitClient">
						<input type="search" name="nomPro" id="headerSearch"
							placeholder="Chercher...">
						<button type="submit">
							<i class="fa fa-search" aria-hidden="true"></i>
						</button>
					</form>
				</div>
				<!-- Favourite Area -->
				<div class="favourite-area">
					<a href="http://karim.local:9090/MeknesShop/wishlist?id=${id}"><img
						src="img/core-img/heart.svg" alt=""></a>
				</div>
				<br><br>
				<!-- User Login Info -->
				<c:if test="${session != null }">

					
					<div class="user-login-info">
					<div class="classynav">
                        <ul>
                           <li><a><img src="img/core-img/user.svg" ></a>
					       <ul class="dropdown">
                                            
                                             <li><a href="deconnection">Compte</a></li>
                                             <li><a href="deconnection">Commandes</a></li>
                                             <li><a href="deconnection">Deconnexion</a></li>
                                       </ul>
                                       </li>
                                       </ul>
                                             
						
						 
					</div>
					</div>
					
					
					<!-- Cart Area -->
					<div class="cart-area">
						<a href="#" id="essenceCartBtn"><img
							src="img/core-img/bag.svg" alt=""> <span>${total1}</span> </a>
					</div>
				</c:if>
				<c:if test="${session == null }">
					<div class="user-login-info">
						<a href="SeConnecter"><img src="img/core-img/user.svg" alt=""></a>
					</div>
				</c:if>


			</div>
			

		</div>
    </header>
</body>
</html>