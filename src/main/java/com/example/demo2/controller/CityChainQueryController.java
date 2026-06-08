package com.example.demo2.controller;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.demo2.entity.City;
import com.example.demo2.entity.Country;
import com.example.demo2.mapper.CityMapper;
import com.example.demo2.mapper.CountyMapper;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CityChainQueryController {

    private final CityMapper cityMapper;
    private final CountyMapper countryMapper;

    @GetMapping("/queryWrapper1")
    @Operation(summary = "組合試煉接串接查資料", description = "使用 eq、likeRight、gt、ge 查資料")
    public ResponseEntity<List<City>> queryWrapper1() {

        // 先查詢亞洲國家的 code 列表
        LambdaQueryWrapper<Country> countryWrapper = new LambdaQueryWrapper<>();
        countryWrapper.eq(Country::getContinent, "Asia")
                .select(Country::getCode);
        List<String> asianCountryCodes = countryMapper.selectList(countryWrapper)
                .stream()
                .map(Country::getCode)
                .collect(Collectors.toList());

        // 主查詢
        LambdaQueryWrapper<City> cityWrapper = new LambdaQueryWrapper<>();
        cityWrapper.likeRight(City::getName, "K") // name LIKE 'K%'
                .in(City::getCountryCode, asianCountryCodes) // countrycode IN (亞洲國家)
                .ge(City::getPopulation, 550000) // population >= 550000
                .between(City::getId, 1000, 2000) // id BETWEEN 1000 AND 2000
                .like(City::getDistrict, "er"); // district LIKE '%er%'

        List<City> cities = cityMapper.selectList(cityWrapper);

        log.info("cityWrapper:{}", Objects.toString(cityWrapper));
        List<City> rstCity = cityMapper.selectList(cityWrapper);

        log.info("rstCity:{}", Objects.toString(rstCity));
        System.out.println("rstCity:" + rstCity);
        return ResponseEntity.status(HttpStatus.OK).body((rstCity));
    }

}
