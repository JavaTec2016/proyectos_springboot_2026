package com.micropotro.Proyecto_ABCC_MySQL.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ListController {
    @GetMapping
    public String ListAlumnos(){
        return "list";
    }
}
