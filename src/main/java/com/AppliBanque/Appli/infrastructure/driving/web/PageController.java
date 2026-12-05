package com.AppliBanque.Appli.infrastructure.driving.web;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageController {

    @GetMapping({"/login"})
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @GetMapping({"/index", "/"})
    public String indexPage() {
        return "index";
    }

    @GetMapping("/accounts")
    public String accountsPage() {
        return "accounts";
    }

    @GetMapping("/stocks")
    public String stocksPage() {
        return "stocks";
    }
    @GetMapping("/404")
    public String notFoundPage() {
        return "404";
    }
    @GetMapping("/403")
    public String forbiddenPage() {
        return "403";
    }
    @GetMapping(value = "/{path:[^\\.]*}")
    public String redirect() {
        return "404";
    }
}
