package com.example05.demo_cat.controller;
import com.example05.demo_cat.dto.CatResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;

@Controller
public class CatController {
    @GetMapping("/")
    public String showCat(Model model) {

        RestTemplate restTemplate = new RestTemplate();

        String apiUrl = "https://api.thecatapi.com/v1/images/search";

        CatResponse[] response =
                restTemplate.getForObject(apiUrl, CatResponse[].class);

        String imageUrl = response[0].getUrl();
        System.out.println("imageUrl" + imageUrl);
        model.addAttribute("catImageUrl", imageUrl);

        return "cat";
    }
}
