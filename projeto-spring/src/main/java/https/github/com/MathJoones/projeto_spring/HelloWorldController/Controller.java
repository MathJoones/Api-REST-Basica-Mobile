package https.github.com.MathJoones.projeto_spring.HelloWorldController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello-world")
public class Controller {

    @GetMapping
    public String Controller() {
        return  "Teste Hello World!";
    }

}
