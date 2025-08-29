package gospelWeb.controller;

import gospelWeb.model.Topic;
import gospelWeb.service.SalvationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@Controller
public class SalvationController {

    @Autowired
    private SalvationService salvationService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("topics", salvationService.getAllTopics());
        return "index";
    }

    @GetMapping("/topic/{id}")
    public String topic(@PathVariable String id, Model model) {
        Optional<Topic> topic = salvationService.getTopicById(id);
        if (topic.isPresent()) {
            model.addAttribute("topic", topic.get());
            return "topic";
        }
        return "redirect:/topic";
    }

    @GetMapping("/prayer")
    public String prayer(Model model) {
        model.addAttribute("prayers", salvationService.getAllPrayers());
        return "prayer";
    }
    
    @GetMapping("/christLife")
    public String christLife() {
    	System.out.println("christLife load ok...");
    
    	return "/christLife";
    }
}
