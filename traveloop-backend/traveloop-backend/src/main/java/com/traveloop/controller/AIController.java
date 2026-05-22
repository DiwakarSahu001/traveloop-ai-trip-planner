//package com.traveloop.controller;
//
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/ai")
//public class AIController {
//
//    @PostMapping("/plan")
//    public String planTrip(@RequestBody String prompt) {
//
//        // 🔥 placeholder (future: OpenAI integration)
//        return "AI Plan generated for: " + prompt;
//    }
//}

package com.traveloop.controller;

import com.traveloop.service.AIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class AIController {

    @Autowired
    private AIService aiService;

    @PostMapping("/plan")
    public String planTrip(@RequestBody String prompt) {
        return aiService.generateTripPlan(prompt);
    }
}