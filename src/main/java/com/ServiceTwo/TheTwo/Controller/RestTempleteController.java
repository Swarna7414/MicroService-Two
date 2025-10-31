package com.ServiceTwo.TheTwo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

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
    public String checkWithParam(@RequestParam String param, @RequestParam String param1){

        String oneUrl = UriComponentsBuilder.fromHttpUrl("http://THEONE/one/checkparameter")
                .queryParam("param",param).toUriString();

        String twoUrl = UriComponentsBuilder.fromHttpUrl("http://THETHREE/three/checkparameter")
                .queryParam("param",param1).toUriString();


        String one = restTemplate.getForObject(oneUrl, String.class);
        String two = restTemplate.getForObject(twoUrl, String.class);

        return one+two;


    }


}
