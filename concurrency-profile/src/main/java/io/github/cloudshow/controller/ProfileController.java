package io.github.cloudshow.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/info")
public class ProfileController {

    @PostMapping("/add")
    public String add() {
        return "add";
    }

    @PostMapping("/del")
    public String del() {
        return "del";
    }

    @PostMapping("/edit")
    public String edit() {
        return "edit";
    }

}
