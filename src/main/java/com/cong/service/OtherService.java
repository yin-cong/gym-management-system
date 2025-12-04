package com.cong.service;

import com.cong.pojo.Other;

import java.util.List;

public interface OtherService {
    List<Other> findAll();

    Boolean deleteById(Integer id);

    Boolean addOther(Other other);
}
