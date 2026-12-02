package com.DevWeb.DevWeb.Controller;

import com.DevWeb.DevWeb.Model.Developer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RequestMapping("/api/v1/developer")
@RestController
public class DeveloperController {

//    @GetMapping("/{id}")
//    public Developer getDeveloperById(@PathVariable Long id){
//        return new Developer();
//    }

    @GetMapping("/{skill1}/{skill2}")
    public ArrayList<Developer> getDeveloperSkills(@PathVariable String Skill1, @PathVariable String skill2){
        return new ArrayList<>();
    }
}
