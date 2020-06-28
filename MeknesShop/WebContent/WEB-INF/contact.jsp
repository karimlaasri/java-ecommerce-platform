<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
         <%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
          <%@ page import="entites.Panier" %>
        <%@ page import="dao.PanierImp"%>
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
    <jsp:include page="header.jsp" />
    <!-- ##### Header Area End ##### -->

    <!-- ##### Right Side Cart Area ##### -->
    <div class="cart-bg-overlay"></div>

    <div class="right-side-cart-area">

        <!-- Cart Button -->
        <div class="cart-button">
            <a href="#" id="rightSideCart"><img src="img/core-img/bag.svg" alt=""> <span>${total1}</span></a>
        </div>

        <div class="cart-content d-flex">

            <!-- Cart List Area -->
            <div class="cart-list">
                <!-- Single Cart Item -->
                  <c:forEach var="panier" items="${panier}">
                <div class="single-cart-item">
                    <a href="http://karim.local:9090/MeknesShop/supprimer_panier?id_p=${panier.id_prod}" class="product-image">
                        <img src="${panier.image}" class="cart-thumb" alt="">
                        <!-- Cart Item Desc -->
                        <div class="cart-item-desc">
                          <span class="product-remove"><i class="fa fa-close" aria-hidden="true"></i></span>
                            <span class="badge">${panier.nomPro}</span>
<%--                             <p class="size">Livraison: ${panier.typeLiv}</p> --%>
                         <%--   <p class="color">Promo: -${panier.promotion}%</p> --%>
                            <p class="price">${panier.prixPro}</p>
                        </div>
                    </a>
                </div>
                </c:forEach>
                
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

<br><br>
		<div class="container">
    <div  class="contact-area  ">

        <div  class="google-map"  >
       
       
            <div > <iframe src="https://maps.google.com/maps?q=presidence%20moulay&t=&z=13&ie=UTF8&iwloc=&output=embed" width="1100" height="500" style="border:0" allowfullscreen></iframe></div>
      
        </div>
<div align ="right" >
        <div  class="contact-info  ">
            <h2>Nous Contacter</h2>
            <p>Meknes Shop est un magasoin en ligne, il s'agit d'une franchise sous le nom virgin qui vient d'ouvrire sa porte au maroc et spécialement a meknes.</p>

            <div class="contact-address mt-50">
                <p><span>address:</span> Marjan Meknes</p>
                <p><span>telephone:</span>+212 693 359 321</p>
                <p><a href="mailto:contact@essence.com">laasri.km@gmail.com</a></p>
            </div>
        </div>
        </div>
        
</div>
    </div>

    <!-- ##### Footer Area Start ##### -->
     <footer class="footer_area clearfix">
        <div class="container">
            <div class="row">
                <!-- Single Widget Area -->
                <div class="col-12 col-md-6">
                    <div class="single_widget_area d-flex mb-30">
                        <!-- Logo -->
                        <div class="footer-logo mr-50">
                            <a href="#"><img src="img/core-img/logoF.png" alt=""></a>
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
    <!-- Google Maps -->
    <script src="https://maps.googleapis.com/maps/api/js?key=AIzaSyAwuyLRa1uKNtbgx6xAJVmWy-zADgegA2s"></script>
    <script src="js/map-active.js"></script>

</body>

</html>