package com.DevWeb.DevWeb.Controller;

import com.DevWeb.DevWeb.Model.Developer;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RequestMapping("/api/v1/developer")
@RestController
public class DeveloperController {

    private final AtomicLong idCounter = new AtomicLong(1);
    private final Map<Long ,Developer> developerStore = new ConcurrentHashMap<>();


    @GetMapping
    public List getDevelopers(){
        return new ArrayList<>(developerStore.values());
    }

    @GetMapping("/{id}")
    public Developer getDeveloperById(@PathVariable Long id){
        return developerStore.get(id);
    }

    @GetMapping("/{skill1}/{skill2}")
    public ArrayList<Developer> getDeveloperSkills(@PathVariable String Skill1, @PathVariable String skill2){
        return new ArrayList<>();
    }

    @PostMapping
    public Developer createDeveloper(@RequestBody Developer developer){
        developer.setId(idCounter.getAndIncrement());
    }

    @PutMapping("/{id}")
    public Developer updateDeveloper(@PathVariable Long id,@RequestBody Developer developer){
        if(!developerStore.containsKey(id)){
            return new Developer();
        }else{
            developerStore.remove(id);
            developerStore.put(id,developer);

            return developer;
        }
    }
}
