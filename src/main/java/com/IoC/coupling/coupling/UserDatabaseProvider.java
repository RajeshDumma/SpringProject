package com.IoC.coupling.coupling;

public class UserDatabaseProvider implements UserDataProvider {
    public String getUserDetails(){
        return "User Details From Database";
    }
}
