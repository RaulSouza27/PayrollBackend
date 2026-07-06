package br.gov.CE.Payroll.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/version")
public class versionController {

    @GetMapping
    public String version() {
        return "1.0";
    }
}
