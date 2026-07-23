package com.sgic.task2.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service

public class StudentSystemService {
    @Value("${app.name}")
    private String appName;
    @Value("${app.version}")
    private String appVersion;

    public String getAppInfo(){
        return "App name: " + appName + " App version: " + appVersion;
    }
}
