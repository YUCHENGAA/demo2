package com.example.demo2.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo2.entity.City;

public interface CityMapper extends BaseMapper<City> {

    List<City> selectByCountryCode(@Param("code") String code);

    List<City> findAsianCitiesWithK();
}
