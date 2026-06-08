package com.example.demo2.sevice.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo2.entity.City;
import com.example.demo2.mapper.CityMapper;
import com.example.demo2.sevice.CityService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CityServiceImpl implements CityService {

    private final CityMapper cityMapper;

    @Override
    public List<City> listAll() {
        // selectList(null) 表示沒有 where 條件 = 查全部
        return cityMapper.selectList(null);
    }

    @Override
    public List<City> listByCountryCode(String code) {
        // 呼叫 XML 中定義的方法
        return cityMapper.selectByCountryCode(code);
    }

    @Override
    public List<City> findAsianCitiesWithK() {
        return cityMapper.findAsianCitiesWithK();
    }
}
