package com.firstSpringApp.first_spring_app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
// @RestController is the combination of @Controller and @ResponseBody
@RequestMapping("/demo/apis") // this is endpoint created so that user request is passed to the correct controller
public class DemoController {

    @GetMapping("/demo1")
    public String getDemo1()
    {
        System.out.println("This is output printed on console");
        return "This output is returned to the user";
    }

    @GetMapping("/demo2") // this is the endpoint so that user request is passed to the correct api
    public String getDemo2()
    {
        System.out.println("This is output printed on console");
        return "This output is returned to the user";
    }

    // we need to test all the apis with postman api
}
