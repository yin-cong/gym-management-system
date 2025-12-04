package com.cong.controller;


import com.cong.mapper.OtherMapper;
import com.cong.pojo.Other;
import com.cong.service.OtherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Transactional
@Controller
@RequestMapping("/Other")
public class OtherController {

    @Autowired
    private OtherMapper otherMapper;

    @Autowired
    private OtherService otherService;

    @RequestMapping("/selOther")
    public String selectOther(Model model) {
        List<Other> OtherList = otherService.findAll();
        model.addAttribute("OtherList", OtherList);
        return "selectOther";
    }

    @RequestMapping("/delOther")
    public String delOther(Integer id) {
        otherService.deleteById(id);
        return "redirect:selOther";
    }

    @RequestMapping("/toAddOther")
    public String toAddClass() {
        return "addOther";
    }

    @RequestMapping("/addOther")
    public String addOther(Other other) {
        otherService.addOther(other);
        return "redirect:selOther";
    }
}
