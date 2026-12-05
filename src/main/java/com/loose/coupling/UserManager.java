package com.loose.coupling;

public class UserManager {
    private UserDataProvider userDataProvider;

     UserManager(UserDataProvider userDataProvider){
         this.userDataProvider = userDataProvider;
     }

    public String getUserInfr(){
       return userDataProvider.getUserDetails();
    }
}
