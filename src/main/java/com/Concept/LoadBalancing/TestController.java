package com.Concept.LoadBalancing;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    private static final Logger log = LoggerFactory.getLogger(TestController.class);

    @GetMapping("/fetch")
    public String Response(HttpServletRequest request){
        int port=request.getLocalPort();
        log.info("running on"+port);
        return " hey there pratham how are you "+request.getLocalPort();
    }
    //test github connection
    //test again
    //test again
    //test again



}
