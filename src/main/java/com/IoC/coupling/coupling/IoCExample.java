package com.IoC.coupling.coupling;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class IoCExample {
    public static void main(String[] args){


        ApplicationContext context =
                new ClassPathXmlApplicationContext("ApplicationIoCLooseCoupling.xml");

        //UserDataProvider databaseProvider = new UserDatabaseProvider();
       // UserManager userManager = new UserManager(databaseProvider);
        UserManager userManager = (UserManager) context.getBean("userManagerWithDataProvider");
        System.out.println(userManager.getUserInfr());

        //UserDataProvider webServicesProvider = new WebServicesDataProvider();
        //UserManager userManagerWithWs = new UserManager(webServicesProvider);

        ApplicationContext context1 =
                new ClassPathXmlApplicationContext("ApplicationIoCLooseCoupling.xml");
        UserManager userManagerWithWeb =(UserManager) context1.getBean("userManagerWithWebServiceProvider");
        System.out.println(userManagerWithWeb.getUserInfr());
    }
}
