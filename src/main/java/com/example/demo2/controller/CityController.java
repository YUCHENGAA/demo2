package com.example.demo2.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo2.entity.City;
import com.example.demo2.sevice.CityService;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CityController {

    private final CityService cityService;

    /**
     * 列出城市，若有 country 參數則依國家代碼過濾
     * @param country
     * @return
     */
    @Operation(summary = "列出城市", description = "可選擇用 country 參數依國家代碼過濾")
    @GetMapping("")
    public List<City> list(
            @RequestParam(value = "country", required = false) String country) {
        // 有帶 country 就走 mapper.xml 的方法；沒帶就全查
        List<City> data = (country == null || country.isBlank())
                ? cityService.listAll()
                : cityService.listByCountryCode(country);
        return data;//
    }

    /**
     * 列出亞洲且名字裡有 K 的城市
     * @return
     */
    @Operation(summary = "列出亞洲且名字裡有 K 的城市")
    @GetMapping("/citys-with-k")
    public List<City> findAsianCitiesWithK() {
        return cityService.findAsianCitiesWithK();
    }
}
