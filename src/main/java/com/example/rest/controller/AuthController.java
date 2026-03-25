//package com.example.rest.controller;
//
//
//import com.example.rest.dto.AuthDTO;
//import lombok.Setter;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.*;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.client.RestTemplate;
//
//@RestController
//@Setter
//public class AuthController {
//
//
//    @Value("${client-id}")
//    private String client_id;
//
//    @Value("${resource-url}")
//    private String resourceServerUrl;
//
//    @Value("${grant-type}")
//    private String grantType;
//
//    @PostMapping("/auth")
//    public String auth(@RequestBody AuthDTO authDTO){
//
//        var header = new HttpHeaders();
//        header.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
//
//        var body = "client_id" + client_id + "&username=" + authDTO.login() + "&password=" + authDTO.password() + "&gran_type" + grantType;
//
//        var requestEntity = new HttpEntity<>(body,header);
//
//        var restTemplate = new RestTemplate();
//
//        var response = restTemplate.exchange(
//                resourceServerUrl,
//                HttpMethod.POST,
//                requestEntity,
//                String.class
//        );
//
//        if(response.getStatusCode().value() == 200){
//            return response.getBody();
//        }
//
//        return null;
//    }
//
//
//
//}
