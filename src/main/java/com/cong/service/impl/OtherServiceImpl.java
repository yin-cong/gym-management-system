package com.cong.service.impl;

import com.cong.mapper.OtherMapper;
import com.cong.pojo.Other;
import com.cong.service.OtherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OtherServiceImpl implements OtherService {

    @Autowired
    private OtherMapper otherMapper;

    @Override
    public List<Other> findAll() {
        return otherMapper.findAll();
    }

    @Override
    public Boolean deleteById(Integer id) {
        return otherMapper.deleteById(id);
    }

    @Override
    public Boolean addOther(Other other) {
        return otherMapper.addOther(other);
    }
}
