package com.example.demo.controller.oldControllers;

import com.example.demo.model.*;
import com.example.demo.services.PersonService;
import com.github.javafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.awt.*;
import java.util.ArrayList;

@Controller
@RequestMapping("/country")

public class CountryController {
    @Qualifier("personServiceDBImpl")
    @Autowired
    private PersonService personService;

    @Autowired
    private Faker fakerData;


    @GetMapping("/all")
    public String getAll(Model model) {
        Cauntry cauntry = new Cauntry("Narnija");
        Flag flag = new Flag(3);
        FlagString[] colors = {new FlagString(10, "red"),
                               new FlagString(20,"green"),
                               new FlagString(10,"blue")};
        int[] size = {20,30,20};
 //       Color[] colors = {Color(0,0,0)};
        flag.setStrings(colors);
        cauntry.setFlag(flag);
        cauntry.setCapital("MainCity");
        cauntry.setPopulation(15600);

        City cityOne = new City ("Transelvanija", 124);
        City cityTwo = new City("Munchen", 321);
        ArrayList<City> citys = new ArrayList<>();
        citys.add(cityOne);
        citys.add(cityTwo);
        cauntry.setCities(citys);


//        model.addAttribute("pageName", "Home Page");
        model.addAttribute("cauntry", cauntry);
//        model.addAttribute("surname", "Farid");
//        model.addAttribute("lastname", "Abdullayev");
//        model.addAttribute("fathername", "Ashraf");
//        model.addAttribute("phone", "051-999-99-02");
        return "cauntryPage";
    }
}
