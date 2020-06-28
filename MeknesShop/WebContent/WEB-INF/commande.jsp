<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
        <%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
    <%@page import="web.Servlet"%>
    
        <%@ page import="entites.Panier" %>

<%@ page import="entites.Produit"%>
<%@ page import="dao.ProduitImp"%>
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
                  <c:forEach var="panier" items="${listPanier}">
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
            <h2>Votre Panier</h2>
             <ul class="summary-table">
                             
             
                    <li><span>Produit</span> <span>Total</span></li>
                    </ul>
                    <br>
                
                  <c:forEach var="panier" items="${listPanier}">

                
                <ul class="summary-table">
                              
                          
                           
                              
                            <li> <span class="product-remove">
                            <a href="http://karim.local:9090/MeknesShop/supprimer_panier?id_p=${panier.id_prod}">
                            <i class="fa fa-close" aria-hidden="true"><b  style= "color:black;"> ${panier.nomPro}</b></i></a>
                            </span>
                            <b style= "color:blue;" >${panier.prixPro}</b></li>
                            
                </ul>
                
                                </c:forEach>
                                <br>
                                 <ul class="summary-table">
                                  
                                  <li><span>Livraison</span><span>Gratuite</span></li>
                                  <li ><span >Total</span> <span>${total}MAD</span></li>
                                  </ul>
                <div class="checkout-btn mt-100">
                    <a href="" class="btn essence-btn">Commander</a>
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
                        <h2>Commande</h2>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- ##### Breadcumb Area End ##### -->

    <!-- ##### Checkout Area Start ##### -->
    <div class="checkout_area section-padding-80">
        <div class="container">
            <div class="row">

                <div class="col-12 col-md-6">
                    <div class="checkout_details_area mt-50 clearfix">

                        <div class="cart-page-heading mb-30">
                            <h5>Détails de facturation</h5>
                        </div>

                        <form  method="Post" action ="ajout_Commande">
                            <div class="row">
                                                       
                                <div class="col-md-6 mb-3">
                                    <label for="first_name">Prénom<span>*</span></label>
                                    <input type="text" class="form-control" name="prenomCl" value="${client.prenomCl}" required>
                                </div>
                                <div class="col-md-6 mb-3">
                                    <label for="last_name">Nom <span>*</span></label>
                                    <input type="text" class="form-control" name="nomCl" value="${client.nomCl}" required>
                                </div>                    
                                 <div class="col-12 mb-4">
                                    <label for="email_address">Email <span>*</span></label>
                                    <input type="email" class="form-control" name="emailCl" value="" required>
                                </div>
                                <div class="col-12 mb-3">
                                    <label for="street_address">Adresse <span>*</span></label>
                                    <input type="text" class="form-control mb-3" name="adrCl" value="" required>
                                </div>                           
                               
                                <div class="col-12 mb-3">
                                    <label for="state">ville <span>*</span></label>
                                    <input type="text" class="form-control" name="ville" value="" required>
                                </div>
                                <div class="col-12 mb-3">
                                    <label for="phone_number">Téléphone<span>*</span></label>
                                    <input type="number" class="form-control" name="telCl" min="0" value="" required>
                                </div>
                                 <div >
                                    <input type="hidden"  name="id_client" value="${client.id_client}">
                                    <input type="hidden"  name="dateCmd" value="${dateCmd}" >
                                    <input type="hidden"  name="prixPro" value="${panier.prixPro}" >
                                    <input type="hidden"  name="numPro" value="${panier.numPro}" >
                                    <input type="hidden"  name="total1" min="${total1}" value="">
                                    <input type="hidden"  name="nomPro" value="${panier.nomPro}">
                                </div>
                               

                                
                                 <div  class="col-12" >
                                  <button type ="Submit" class="btn essence-btn">Commander</button>
                                    </div>
                                
                            </div>
                        </form>
                    </div>
                </div>

                <div class="col-12 col-md-6 col-lg-5 ml-lg-auto">
                    <div class="order-details-confirmation">

                        <div class="cart-page-heading">
                            <h5>Votre Commande</h5>
                            <p>Details</p>
                        </div>
                         <ul class="order-details-form mb-4">
                            <li><span>Produit</span> <span>Total</span></li></ul>
                  <c:forEach var="panier" items="${listPanier}">
                       
                           <ul class="order-details-form mb-4"> 
                            <li> <span >
                            <a href="http://karim.local:9090/MeknesShop/supprimer_panier1?id_p=${panier.id_prod}">
                            <i class="fa fa-close" aria-hidden="true" role ="button"> <b  style= "color:black;"> ${panier.nomPro}</b></i></a>
                            </span>
                            <b style= "color:blue;" >${panier.prixPro}</b></li>
                            
                </ul>
                            
                           
                        </ul>
                  </c:forEach>
                  <ul class="order-details-form mb-4"> 
                  <li><span>Livraison</span><span>Gratuite</span></li>
                  <li><span>Total</span> <span>${total}Mad</span></li>
                        </ul>
                        <div id="accordion" role="tablist" class="mb-4">
                            <div class="card">
                                <div class="card-header" role="tab" id="headingOne">
                                    <h6 class="mb-0">
                                        <a data-toggle="collapse" href="fff" aria-expanded="false" aria-controls="collapseOne"></i>Paiement</a>
                                    </h6>
                                </div>

                                <div id="collapseOne" class="collapse" role="tabpanel" aria-labelledby="headingOne" data-parent="#accordion">
                                    
                                </div>
                            </div>
                            <div class="card">
                                <div class="card-header" role="tab" id="headingTwo">
                                    <h6 class="mb-0">
                                        <a class="collapsed" data-toggle="collapse" href="#collapseTwo" aria-expanded="false" aria-controls="collapseTwo"><i class="fa fa-circle-o mr-3"></i>Paiement a la livraison</a>
                                    </h6>
                                </div>
								<div id="collapseTwo" class="collapse" role="tabpanel"
									aria-labelledby="headingTwo" data-parent="#accordion">
									<div class="card-body">
										<label class="checkbox-inline"><br><input type="checkbox" value="" >
										<span>-</span>Le paiement doit etre en liquide, vous devez avoir la monnaie necessaire a l'expédition.</label>
										
											
										</div>
									</div>

								</div>
							</div>
                            <div class="card">
                                <div class="card-header" role="tab" id="headingThree">
                                    <h6 class="mb-0">
                                        <a class="collapsed" data-toggle="collapse" href="#collapseThree" aria-expanded="false" aria-controls="collapseThree"><i class="fa fa-circle-o mr-3"></i>Carte de crédit</a>
                                   
                                    </h6>
                                </div>
                                <br>
                                 
                                <div   id="collapseThree" class="collapse" role="tabpanel" aria-labelledby="headingThree" data-parent="#accordion">
                                    <div class="card-body">
										<label for="state">Numéro de Carte<span>*</span><span>  </span><span>  </span><img src="img/visa.png" ><span>  </span><img src="img/mastercard.png" ><span>  </span><img src="img/discover.png" >
										</label> 
										<br>
										<input
											type="text" class="form-control" name="carte" placeholder="NUMERO DE CARTE" required> 
									
									<br>
										<label
											for="first_name">Code Secret<span>*</span>
										</label> 
										<input type="password" class="form-control" name="codecarte"
											placeholder ="***" required>

									</div>
                                </div>
                            </div>
                          
                        
                </div>
            </div>
        </div>
    </div>
      </div>
    <!-- ##### Checkout Area End ##### -->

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
    Copyright &copy;<script>document.write(new Date().getFullYear());</script><i> All rights reserved | Laasri Karim</i><a href="https://colorlib.com" target="_blank"></a>
    <!-- Link back to Colorlib can't be removed. Template is licensed under CC BY 3.0. -->
                    </p>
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