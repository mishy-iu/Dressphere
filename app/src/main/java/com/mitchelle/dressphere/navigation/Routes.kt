package com.mitchelle.dressphere.navigation

const val ROUT_HOME = "home"
const val ROUT_ABOUT = "about"
const val ROUT_SPLASH = "splash"
const val ROUT_CATEGORY = "category"
const val ROUT_DETAIL = "detail"
const val ROUT_ITEM = "item"
const val ROUT_INTENT = "intent"
const val ROUT_FORM = "form"

const val ROUT_CART = "cart"
const val ROUT_CHECKOUT = "checkout"
const val ROUT_PROFILE = "profile"







//Auth

const val ROUT_REGISTER= "register"
const val ROUT_LOGIN= "login"



//CRUD
//Product
const val ROUT_ADD_PRODUCT = "add_product"
const val ROUT_PRODUCT_LIST = "product_list"
const val ROUT_EDIT_PRODUCT = "edit_product/{productId}"

// ✅ Helper function for navigation
fun editProductRoute(productId: Int) = "edit_product/$productId"