<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
        <%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
    <%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
    <%@page import="web.Servlet"%>

<%@ page import="entites.Produit"%>
<%@ page import="entites.Commande"%>
<%@ page import="entites.Client"%>

<%@ page import="dao.ClientImp"%>

<%@ page import="dao.ProduitImp"%>
<%@ page import="dao.CommandeImp"%>


<!DOCTYPE html>
<html lang="en">

<head>

    <!-- Required meta tags-->
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <meta name="description" content="au theme template">
    <meta name="author" content="Hau Nguyen">
    <meta name="keywords" content="au theme template">

    <!-- Title Page-->
    <title>Clients</title>

    <!-- Fontfaces CSS-->
    <link href="css4/font-face.css" rel="stylesheet" media="all">
    <link href="vendor4/font-awesome-4.7/css/font-awesome.min.css" rel="stylesheet" media ="all">
    <link href="vendor4/font-awesome-5/css/fontawesome-all.min.css" rel="stylesheet" media="all">
    <link href="vendor4/mdi-font/css/material-design-iconic-font.min.css" rel="stylesheet" media="all">

    <!-- Bootstrap CSS-->
    <link href="vendor4/bootstrap-4.1/bootstrap.min.css" rel="stylesheet" media="all">

    <!-- Vendor CSS-->
    <link href="vendor4/animsition/animsition.min.css" rel="stylesheet" media="all">
    <link href="vendor4/bootstrap-progressbar/bootstrap-progressbar-3.3.4.min.css" rel="stylesheet" media="all">
    <link href="vendor4/wow/animate.css" rel="stylesheet" media="all">
    <link href="vendor4/css-hamburgers/hamburgers.min.css" rel="stylesheet" media="all">
    <link href="vendor4/slick/slick.css" rel="stylesheet" media="all">
    <link href="vendor4/select2/select2.min.css" rel="stylesheet" media="all">
    <link href="vendor4/perfect-scrollbar/perfect-scrollbar.css" rel="stylesheet" media="all">

    <!-- Main CSS-->
    <link href="css4/theme.css" rel="stylesheet" media="all">

</head>

<body class="animsition">
    <div class="page-wrapper">
        <!-- HEADER MOBILE-->
        <header class="header-mobile d-block d-lg-none">
            <div class="header-mobile__bar">
                <div class="container-fluid">
                    <div class="header-mobile-inner">
                        <a class="logo" href="index.html">
                            <img src="img/core-img/logoF.png" alt="CoolAdmin" />
                        </a>
                        <button class="hamburger hamburger--slider" type="button">
                            <span class="hamburger-box">
                                <span class="hamburger-inner"></span>
                            </span>
                        </button>
                    </div>
                </div>
            </div>
            <nav class="navbar-mobile">
                <div class="container-fluid">
                    <ul class="navbar-mobile__list list-unstyled">
                        <li class="has-sub">
                            <a class="js-arrow" href="#">
                                <i class="fas fa-tachometer-alt"></i>Dashboard</a>
                            <ul class="navbar-mobile-sub__list list-unstyled js-sub-list">
                                <li>
                                    <a href="index.html">Dashboard 1</a>
                                </li>
                                <li>
                                    <a href="index2.html">Dashboard 2</a>
                                </li>
                                <li>
                                    <a href="index3.html">Dashboard 3</a>
                                </li>
                                <li>
                                    <a href="index4.html">Dashboard 4</a>
                                </li>
                            </ul>
                        </li>
                       
                       
                    </ul>
                </div>
            </nav>
        </header>
        <!-- END HEADER MOBILE-->

        <!-- MENU SIDEBAR-->
        <aside class="menu-sidebar d-none d-lg-block">
            <div class="logo">
                <a href="#">
                    <img src="images4/icon/logoF.png" alt="Cool Admin" />
                </a>
            </div>
            <div class="menu-sidebar__content js-scrollbar1">
                <nav class="navbar-sidebar">
                    <ul class="list-unstyled navbar__list">
                        <li class="has-sub">
                            <a class="js-arrow" href="#">
                                <i class="fas fa-tachometer-alt"></i>Gestion</a>
                            <ul class="list-unstyled navbar__sub-list js-sub-list">
                              <li><a href="listProdAd"> <i class="fa fa-hdd-o"></i> Gestion des Produits
								</a></li>
								
								<li><a href="listCmd"> <i class="fa fa-inbox">
								</i> Gestion Commandes
								</a></li>
								
								<li><a href="listClient"> <i class="fa fa-users">
								</i> Gestion des Clients
								</a></li>
                                
                            </ul>
                        
                    </ul>
                </nav>
            </div>
        </aside>
        <!-- END MENU SIDEBAR-->

        <!-- PAGE CONTAINER-->
        <div class="page-container">
            <div>       <!-- HEADER DESKTOP-->
             <header   class="header-desktop1" >
                <div  class="section__content section__content--p30">
                    <div    class="container-fluid" >
                        <div   class="header-wrap">
                        </div>
                        </div>
                        </div></header>
                     </div>
            <header   class="header-desktop" >
                <div  class="section__content section__content--p30">
                   
                            <div  align ="right" class="header-button">                     
                                <div class="account-wrap">
                                    <div class="account-item clearfix js-item-menu">
                                        <div class="image">
                                            <img src="images4/icon/ClientP.png" alt="John Doe" />
                                        </div>
                                        <div class="content">
                                            <a class="js-acc-btn" href="#">Laasri</a>
                                        </div>
                                        <div class="account-dropdown js-dropdown">
                                            <div class="info clearfix">
                                                <div class="image">
                                                    <a href="#">
                                                        <img src="images4/icon/ClientP.png" alt="John Doe" />
                                                    </a>
                                                </div>
                                                <div class="content">
                                                    <h5 class="name">
                                                        <a href="#">Laasri</a>
                                                    </h5>
                                                    <span class="email"></span>
                                                </div>
                                            </div>
                                            <div class="account-dropdown__body">
                                                <div class="account-dropdown__item">
                                                    <a href="#">
                                                        <i class="zmdi zmdi-account"></i>Account</a>
                                                </div>
                                                <div class="account-dropdown__item">
                                                    <a href="#">
                                                        <i class="zmdi zmdi-settings"></i>Setting</a>
                                                </div>
                                                <div class="account-dropdown__item">
                                                    <a href="#">
                                                        <i class="zmdi zmdi-money-box"></i>Billing</a>
                                                </div>
                                            </div>
                                            <div class="account-dropdown__footer">
                                                <a href="http://karim.local:9090/MeknesShop/deconnection">
                                                    <i class="zmdi zmdi-power"></i>Deconnexion</a>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                
            </header>
            <!-- END HEADER DESKTOP-->

            <!-- MAIN CONTENT-->
            
            <div class="main-content">
				<div class="form-header col-md-6 offset-md-3">
					<br> <input class="au-input au-input--xl " type="text"
						name="search" placeholder="Chercher Produit..." />
					<button class="au-btn--submit" type="submit">
						<i class="zmdi zmdi-search"></i>
					</button>
				</div>  

				
				
				<div class="section__content section__content--p30">
                   
                    <div class="container-fluid">
                        <div class="row">
                           
                            <div class="col-md-12">
              
                            <div class="table-responsive table-responsive-data2">
                           
                                    <table  class="table table-data2">
                                                                           
                                                                     
                                       
                                        <thead>
                                        
                                      
											
												
											<tr>  
											    <th></th>
                                                <th>Num Client</th>
                                                <th>Nom </th>
                                                <th>Prenom</th>
                                                <th>Mdp</th>
                                                <th>Email</th>
                                                <th>Adresse</th>
                                               
                                            </tr>
                                           
                                        </thead>
                                        
                                        <c:forEach var="ListeCl" items="${listClient}">
                                       
                                        <tbody>
                                            <tr class="tr-shadow">
                                            <td></td>
													<td>#${ListeCl.id_client}</td>
													<td>${ListeCl.nomCl}</td>
													<td>${ListeCl.prenomCl}</td>
													<td>${ListeCl.mdpCl}</td>
													<td>${ListeCl.emailCl}</td>
													<td>${ListeCl.adrCl}</td>

													
                                                
                                                
                                                <td>
                                                    <div class="table-data-feature">

															<a href="http://karim.local:9090/MeknesShop/modifier_client?id_client=${ListeCl.id_client}" class="item" data-toggle="tooltip" data-placement="top" title="Editer" role="button"> 
															<i class="zmdi zmdi-edit"></i>
															</a>
															
															 <a href="http://karim.local:9090/MeknesShop/supprimer_Client?id_client=${ListeCl.id_client}" class="item" data-toggle="tooltip" data-placement="top" title="Supprimer" role="button" >
                                                          <i class="zmdi zmdi-delete"></i>
                                                        </a>
                                                       
                                                    </div>
                                                </td>
                                            </tr>
                                            <tr class="spacer"></tr>
                                            
                                           
                                        </tbody>
                                        </c:forEach>
                                    </table>
                                </div>
     
     </div>
                         
                                                                                  
     
                    </div>
                </div>
            </div>
        </div>
</div>
    </div>

    <!-- Jquery JS-->
    <script src="vendor4/jquery-3.2.1.min.js"></script>
    <!-- Bootstrap JS-->
    <script src="vendor4/bootstrap-4.1/popper.min.js"></script>
    <script src="vendor4/bootstrap-4.1/bootstrap.min.js"></script>
    <!-- Vendor JS       -->
    <script src="vendor4/slick/slick.min.js">
    </script>
    <script src="vendor4/wow/wow.min.js"></script>
    <script src="vendor4/animsition/animsition.min.js"></script>
    <script src="vendor4/bootstrap-progressbar/bootstrap-progressbar.min.js">
    </script>
    <script src="vendor4/counter-up/jquery.waypoints.min.js"></script>
    <script src="vendor4/counter-up/jquery.counterup.min.js">
    </script>
    <script src="vendor4/circle-progress/circle-progress.min.js"></script>
    <script src="vendor4/perfect-scrollbar/perfect-scrollbar.js"></script>
    <script src="vendor4/chartjs/Chart.bundle.min.js"></script>
    <script src="vendor4/select2/select2.min.js">
    </script>

    <!-- Main JS-->
    <script src="js4/main.js"></script>

</body>

</html>
<!-- end document-->
