package com.IoC.coupling.coupling;

public class WebServicesDataProvider implements UserDataProvider {
    @Override
    public String getUserDetails() {
        return "Fetching data from web services";
    }
}
