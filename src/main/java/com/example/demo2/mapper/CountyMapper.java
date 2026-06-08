package com.example.demo2.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo2.entity.Country;

public interface CountyMapper extends BaseMapper<Country> {
    void save(Country country);
}
