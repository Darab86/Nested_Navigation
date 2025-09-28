package com.example.training

sealed class Screens(val route : String){
    object ScreenLoginRoute : Screens(route = "Login")
    object ScreenForgetPassRoute : Screens(route = "ForgetPass")
    object ScreenRegisterRoute : Screens(route = "Register")
    object ScreenHomeRoute : Screens(route = "Home")
    object ScreenARoute : Screens(route = "Screen A")
    object ScreenBRoute : Screens(route = "Screen B")
    object AuthRoute : Screens(route = "Auth")
    object AppRoute : Screens(route = "App")
}
