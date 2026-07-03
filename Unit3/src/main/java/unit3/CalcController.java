package unit3;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalcController {
    @GetMapping("/cl/{oper}")
    public String getCL(@PathVariable(name = "oper") String oper, @RequestParam(name = "a") double a, @RequestParam(name = "b") double b,
                       Model model) {
        double res = 0;
        switch (oper){
            case "add":
                res =  a + b;
                break;
            case "sub":
                res = a - b;
                break;
            default:
                res = 0;
        }

        model.addAttribute("res", res);
        return "cl";
    }
}
