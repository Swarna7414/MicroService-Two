package com.ServiceTwo.TheTwo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/onerest")
public class RestTempleteController {

    @Autowired
    private RestTemplate restTemplate;

    public RestTempleteController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/check")
    public String check(){
        String one = restTemplate.getForObject("http://THEONE/one/check", String.class);
        String two = restTemplate.getForObject("http://THETHREE/three/check", String.class);

        return one+two;
    }

    @GetMapping("/checkWithParam")
    public String checkWithParam(){
        String one = restTemplate.getForObject("http://THEONE/one/checkparameter", String.class);
        String two = restTemplate.getForObject("http://THETHREE/three/checkparameter", String.class);

        return one+two;
    }


}
