/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parkingmanagmentsystem;

public class logindata {
String name;
String password;
String Usertype;
public logindata(String name,String password,String Usertype){
this.name=name;
this.password=password;
this.Usertype=Usertype;
}
public String getName(){
    return name;
}
public String displogininfo(){
    return "Name:"+this.name+"\nUsetype:"+this.Usertype;
}
}