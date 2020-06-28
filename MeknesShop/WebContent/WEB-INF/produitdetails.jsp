<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
    <%@page import="web.Servlet"%>
    
        <%@ page import="entites.Produit" %>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="description" content="">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <!-- The above 4 meta tags *must* come first in the head; any other head content must come *after* these tags -->

    <!-- Title  -->
    <title>Meknes Shop</title>

    <!-- Favicon  -->
    <link rel="icon" href="img/core-img/favicon.ico">

    <!-- Core Style CSS -->
    <link rel="stylesheet" href="css/core-style.css">
    <link rel="stylesheet" href="style.css">

</head>

<body>
    <!-- ##### Header Area Start ##### -->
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
                            <li><a href="boutique.jsp">Boutique</a></li>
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
            <div class="header-meta d-flex clearfix justify-content-end">
                <!-- Search Area -->
                <div class="search-area">
                   <form method="Post" action="ChercherProduitClient">
                        <input type="search" name="nomPro" id="headerSearch" placeholder="Chercher...">
                        <button type="submit"><i class="fa fa-search" aria-hidden="true"></i></button>
                    </form>
                </div>
                <!-- Favourite Area -->
                <div class="favourite-area">
                    <a href="#"><img src="img/core-img/heart.svg" alt=""></a>
                </div>
                <!-- User Login Info -->
                <div class="user-login-info">
                    <a href="SeConnecter"><img src="img/core-img/user.svg" alt=""></a>
                </div>
                <!-- Cart Area -->
                <div class="cart-area">
                    <a href="#" id="essenceCartBtn"><img src="img/core-img/bag.svg" alt=""> <span>${total1}</span></a>
                </div>
            </div>

        </div>
    </header>
    <!-- ##### Header Area End ##### -->

    <!-- ##### Right Side Cart Area ##### -->
    <div class="cart-bg-overlay"></div>

    <div class="right-side-cart-area">

        <!-- Cart Button -->
        <div class="cart-button">
            <a href="#" id="rightSideCart"><img src="img/core-img/bag.svg" alt="">  <span>${total1}</span></a>
        </div>

        <div class="cart-content d-flex">

            <!-- Cart List Area -->
             <div class="cart-list">
                  <form action="ajout_panier"  method ="get">
            
                <!-- Single Cart Item -->
          <c:forEach var="panier" items="${panier}">
                <div class="single-cart-item">
                    <a class="product-image">
                        <img src="${panier.image}" class="cart-thumb" alt=""></a>
                        <!-- Cart Item Desc -->
                        <div class="cart-item-desc">
                          <span class="product-remove"  ><a href="http://karim.local:9090/MeknesShop/supprimer_panier?id_p=${panier.id_prod}"></a><i class="fa fa-close" aria-hidden="true"></i></span>
                            <span class="badge">${panier.nomPro}</span>
<%--                             <p class="size">Livraison: ${panier.typeLiv}</p> --%>
                            <p class="color">Promo: -${panier.promotion}%</p>
                            <p class="price">${panier.prixPro}</p>
                        </div>                 
                </div>
                </c:forEach>
                </form>
            </div>


            <!-- Cart Summary -->
            <div class="cart-amount-summary">
             <ul class="summary-table">
                    <li><span>Produit</span> <span>Total</span></li>
                    </ul>
                    <br>
                  <c:forEach var="panier" items="${panier}">

                
                <ul class="summary-table">
                   
                            <li><span>${panier.nomPro}</span> <span>${panier.prixPro}</span></li>
                            
                </ul>
                
                                </c:forEach>
                                <br>
                                 <ul class="summary-table">
                                  
                                  <li><span>Livraison</span><span>Gratuite</span></li>
                                  <li ><span >Total</span> <span>${total}MAD</span></li>
                                  </ul>
                <div class="checkout-btn mt-100">
                    <a href="http://karim.local:9090/MeknesShop/commande" class="btn essence-btn">Commander</a>
                </div>
            </div>
            
        </div>
        
    </div>
    <!-- ##### Right Side Cart End ##### -->
<br><br><br><br>
    <!-- ##### Single Product Details Area Start ##### -->
    <section class="single_product_details_area d-flex align-items-center">

        <!-- Single Product Thumb -->
        <div align="center" class="single_product_thumb clearfix">
                <img width="500" height="100" src="${produit.image}" alt="">
                
            </div>
       

        <!-- Single Product Description -->
        <div class="single_product_desc clearfix">
            <span></span>
            <a href="cart.html">
                <h2>${produit.nomPro}</h2>
            </a>
            <p class="product-price">${produit.prixPro} Mad</p>
            <p class="product-desc">${produit.desProd}</p>

            <!-- Form -->
                <!-- Select Box -->
                
                <!-- Cart & Favourite Box -->
                <div class="cart-fav-box d-flex align-items-center">
                    <!-- Cart -->
					<div class="add-to-cart-btn">
						<a
							href="http://karim.local:9090/MeknesShop/ajout_panier?id_p=${produit.id_prod}&&id_u=${id}"
							class="btn essence-btn" role ="button" >Ajouter au panier</a>
					</div>
					<!-- Favourite -->
                    <div class="product-favourite ml-4">
                        <a href="http://karim.local:9090/MeknesShop/ajout_wish?id_p=${produit.id_prod}&&id_u=${id}" class="favme fa fa-heart"></a>
                    </div>
                </div>
        </div>
    </section>
    <!-- ##### Single Product Details Area End ##### -->
<br><br>
    <!-- ##### Footer Area Start ##### -->
   <footer class="footer_area clearfix">
        <div class="container">
            <div class="row">
                <!-- Single Widget Area -->
                <div class="col-12 col-md-6">
                    <div class="single_widget_area d-flex mb-30">
                        <!-- Logo -->
                        <div class="footer-logo mr-50">
                            <a href="#"><img src="img/core-img/logodownf.jpg" alt=""></a>
                        </div>
                        <!-- Footer Menu -->
                        <div class="footer_menu">
                            <ul>
                                <li><a href="Smartphones">Boutique</a></li>
                                <li><a href="contact">Contact</a></li>
                            </ul>
                        </div>
                    </div>
                </div>
                <!-- Single Widget Area -->
                
                </div>
            </div>

            <div class="row align-items-end">
                <!-- Single Widget Area -->
                <div class="col-12 col-md-6">
                   
                </div>
                <!-- Single Widget Area -->
                <div class="col-12 col-md-6">
                    <div class="single_widget_area">
                        <div class="footer_social_area">
                            <a href="#" data-toggle="tooltip" data-placement="top" title="Facebook"><i class="fa fa-facebook" aria-hidden="true"></i></a>
                            <a href="#" data-toggle="tooltip" data-placement="top" title="Instagram"><i class="fa fa-instagram" aria-hidden="true"></i></a>
                            <a href="#" data-toggle="tooltip" data-placement="top" title="Twitter"><i class="fa fa-twitter" aria-hidden="true"></i></a>
                            <a href="#" data-toggle="tooltip" data-placement="top" title="Pinterest"><i class="fa fa-pinterest" aria-hidden="true"></i></a>
                            <a href="#" data-toggle="tooltip" data-placement="top" title="Youtube"><i class="fa fa-youtube-play" aria-hidden="true"></i></a>
                        </div>
                    </div>
                </div>
            </div>

<div class="row mt-5">
                <div class="col-md-12 text-center">
                    <p>
                        <!-- Link back to Colorlib can't be removed. Template is licensed under CC BY 3.0. -->
    Copyright &copy;<script>document.write(new Date().getFullYear());</script> All rights reserved | Laasri Karim</i><a href="https://colorlib.com" target="_blank"></a>
    <!-- Link back to Colorlib can't be removed. Template is licensed under CC BY 3.0. -->
                    </p>
                </div>
            </div>

        </div>
    </footer>
    <!-- ##### Footer Area End ##### -->

    <!-- jQuery (Necessary for All JavaScript Plugins) -->
    <script src="js/jquery/jquery-2.2.4.min.js"></script>
    <!-- Popper js -->
    <script src="js/popper.min.js"></script>
    <!-- Bootstrap js -->
    <script src="js/bootstrap.min.js"></script>
    <!-- Plugins js -->
    <script src="js/plugins.js"></script>
    <!-- Classy Nav js -->
    <script src="js/classy-nav.min.js"></script>
    <!-- Active js -->
    <script src="js/active.js"></script>

</body>

</html>