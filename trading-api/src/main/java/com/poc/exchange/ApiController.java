package com.poc.exchange;

import com.poc.common.ApiResult;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class ApiController {


    @PostMapping("/")
    public ResponseEntity<ApiResult<String>> createOrder() {
        return ResponseEntity.ok(ApiResult.success(""));
    }


}
