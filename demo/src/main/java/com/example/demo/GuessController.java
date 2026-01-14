package com.example.demo;
import java.util.Random;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
public class GuessController {
    int number= new Random().nextInt(100)+1;
    int attempts=3;
    int score=0;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("attempts", attempts);
    model.addAttribute("msg", ""); 
     model.addAttribute("score", score);
        return "index";
    }
    @PostMapping("/guess")
    public String guess(@RequestParam int userguess, Model model){
        attempts--;
        if(userguess==number){
            score=3-attempts;
            model.addAttribute("msg", "Congratulations! You guess the correct number.");
            attempts=0;
        }
        else if(userguess > number){
            model.addAttribute("msg","The number is smaller");
        }
        else{
            model.addAttribute("msg", "The number is greater");
        }
       if(attempts==0 && userguess!=number){
            model.addAttribute("msg","You've exhausted all attempts. The correct number was:" +number);
        }
        
            model.addAttribute("attempts", attempts);
            model.addAttribute("score", score);
        return "index";

    }
    @GetMapping("/reset")
    public String reset(Model model) {
        number=new Random().nextInt(100)+1;
        attempts=3;
        score=0;
        model.addAttribute("attempts",attempts );
        model.addAttribute("score", score);
        model.addAttribute("msg", "Game reset! Start guessing again.");
        return "index";
    }
    
    
}
