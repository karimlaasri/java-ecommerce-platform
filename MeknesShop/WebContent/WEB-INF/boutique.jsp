<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
        <%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
          <%@ page import="entites.Panier" %>
        <%@ page import="dao.PanierImp"%>
              <%@ page import="entites.Wishlist" %>
        <%@ page import="dao.WishlistImp"%>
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

    <!-- ##### Breadcumb Area Start ##### -->
    <div class="breadcumb_area bg-img" style="background-image: url(img/bg-img/breadcumb.jpg);">
        <div class="container h-100">
            <div class="row h-100 align-items-center">
                <div class="col-12">
                    <div class="page-title text-center">
                        <h2>Smartphones</h2>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- ##### Breadcumb Area End ##### -->

    <!-- ##### Shop Grid Area Start ##### -->
    <section class="shop_grid_area section-padding-80">
        <div class="container">
            <div class="row">
                <div class="col-12 col-md-4 col-lg-3">
                    <div class="shop_sidebar_area">
                        <!-- ##### Single Widget ##### -->
                        <div class="widget catagory mb-50">
                            <!-- Widget Title -->
                            <h6 class="widget-title mb-30">Catégories</h6>

                            <!--  Catagories  -->
                            <div class="catagories-menu">
                                <ul id="menu-content2" ">
                                    <!-- Single Item -->
                                    <li data-toggle="collapse" data-target="#clothing">
                                        <ul class="sub-menu collapse show" id="clothing">
                                            <li><a href="Smartphones">Smartphones </a></li>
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
                                    <!-- Single Item -->
                                   
                                </ul>
                            </div> 
                            <br>
                            <div class="widget brands mb-50">
                            <!-- Widget Title 2 -->
                            <p class="widget-title mb-30" style= "color:blue;"  >Filtre :</p>
                            <div class="menu-content2">
                                <ul>
                                    <li><a href="http://karim.local:9090/MeknesShop/sort?select=asc" style= "color:black">Prix: Ascendant</a></li>
                                    <li><a href="http://karim.local:9090/MeknesShop/sort?select=desc" style= "color:black;">Prix: Descendant</a></li>
                                    
                                </ul>
                            </div>
                        </div>
                        </div>

                        <!-- ##### Single Widget ##### -->
                       
                        <!-- ##### Single Widget ##### -->
                        
                    </div>
                </div>

                <div class="col-12 col-md-8 col-lg-9">
                    <div class="shop_grid_product_area">
                        <div class="row">
                            <div class="col-12">
                                <div class="product-topbar d-flex align-items-center justify-content-between">
                                    <!-- Total Products -->
                                    <div class="total-products">
                                        <p><span>${AllProd}</span> produit trouvé</p>
                                    </div>
                                    <!-- Sorting -->
<!--                                     <div class="product-sorting d-flex"> -->
<!--                                         <p>Prix:</p> -->
<!-- <!--                                        <button><a  href ="http://karim.local:9090/MeknesShop/sort?select=asc">Ascendant</a></button> --> 
<!-- <!--                                        <button><a  href ="http://karim.local:9090/MeknesShop/sort?select=desc">Descendant</a></button> --> 
<!--                                         <form action="sort" method="post"> -->
                                            
<!--                                             <select name="select"> -->
                                              
<!--                                                 <option value="value">Populaire</option> -->
<!--                                                 <option value="value">Nouveau</option> -->
<!--                                                 <option value="asc"><a  href ="http://karim.local:9090/MeknesShop/sort?select=asc"> Prix: Ascendant</a></option>                         -->
<!--                                                 <option value="desc"><a  href ="http://karim.local:9090/MeknesShop/sort?select=desc">Prix: Descendant </a></option> -->
                                                
<!--                                             </select> -->
                                            
<!--                                             <input type="submit" class="d-none" value=""> -->
<!--                                         </form> -->
<!--                                     </div> -->
                                </div>
                            </div>
                        </div>
						
						
						
                        <div class="row" >
                            <!-- Single Product --> 
                             
                          <c:forEach var="Smartphones" items="${listProd}" >
                                                                              
                            <div class="col-12 col-sm-6 col-lg-4" >
                                <div    class="single-product-wrapper">
                                    <!-- Product Image -->
                                    
                                    <div class="product-img" >
                                    
                                        <img   height ="120" width ="120" src= "${Smartphones.image}"  alt=""  >
                                        <!-- Hover Thumb -->

                                        <!-- Product Badge -->
												
												<c:if test="${Smartphones.promotion == 0 }">
												
												</c:if>
												<div class="product-badge offer-badge">
												<c:if test="${Smartphones.promotion != 0 }">
												
												 <span>-${Smartphones.promotion}%</span>
												</c:if>
												
												
												
												
                                        </div>
                                        <!-- Favourite -->
                                        <div class="product-favourite">
                                            <a href="http://karim.local:9090/MeknesShop/ajout_wish?id_p=${Smartphones.id_prod}&&id_u=${id}" class="favme fa fa-heart" role="button"></a>
                                        </div>
                                    </div>

                                    <!-- Product Description -->
                                    <div class="product-description">
                                       <a href="produitdetails.jsp">
                                            <h6>${Smartphones.nomPro}</h6>
                                        </a>
                                        <span>${Smartphones.desProd}</span>
                                        
                                        <p class="product-price">${Smartphones.prixPro} Mad</p>

                                        <!-- Hover Content -->
                                        <div class="hover-content">
                                            <!-- Add to Cart -->
                                            
                                            <div class="add-to-cart-btn">
                                                <a href="http://karim.local:9090/MeknesShop/produitdetails?id_p=${Smartphones.id_prod}" class="btn essence-btn">Ajouter au panier</a>
                                            </div>
                                        </div>
                                        
                                    </div>

                                </div>
                                
                            </div>
                                                                                                  </c:forEach>
                            
                            </div>
                            
<br>


                           

                        
                    </div>
                    </div>
                    
                    <!-- Pagination -->
                    <nav aria-label="navigation">
                        <ul class="pagination mt-50 mb-70">
                            <li class="page-item"><a class="page-link" href="#"><i class="fa fa-angle-left"></i></a></li>
                            <li class="page-item"><a class="page-link" href="#">1</a></li>
                            <li class="page-item"><a class="page-link" href="#">2</a></li>
                            <li class="page-item"><a class="page-link" href="#">3</a></li>
                            <li class="page-item"><a class="page-link" href="#">...</a></li>
                            <li class="page-item"><a class="page-link" href="#">21</a></li>
                            <li class="page-item"><a class="page-link" href="#"><i class="fa fa-angle-right"></i></a></li>
                        </ul>
                    </nav>
                </div>
            </div>
        </div>
    </section>
    <!-- ##### Shop Grid Area End ##### -->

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