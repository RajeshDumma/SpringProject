package com.loose.coupling;

public class LooseCoupling {
    public static void main(String[] args){
        UserDataProvider databaseProvider = new UserDatabaseProvider();
        UserManager userManager = new UserManager(databaseProvider);
        System.out.println(userManager.getUserInfr());

        UserDataProvider webServicesProvider = new WebServicesDataProvider();
        UserManager userManagerWithWs = new UserManager(webServicesProvider);
        System.out.println(userManagerWithWs.getUserInfr());
    }
}
