package com.example.billing.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class WebController {

    // This regex matches all routes that do NOT contain a period.
    // This ensures API calls and static assets (.js, .css, .png) are ignored,
    // but UI routes like /billing or /products are forwarded to React.
    @RequestMapping(value = { "/", "/{x:[\\w\\-]+}", "/{x:^(?!api$).*$}/*/{y:[\\w\\-]+}" })
    public String redirect() {
        return "forward:/index.html";
    }
}