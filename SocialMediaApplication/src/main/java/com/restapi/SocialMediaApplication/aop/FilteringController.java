package com.restapi.SocialMediaApplication.aop;

import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import com.restapi.SocialMediaApplication.SomeBean;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class FilteringController {
    @GetMapping("/filtering")
    public MappingJacksonValue filtering(){
        SomeBean bean = new SomeBean("field1", "field2", "field3");
        MappingJacksonValue jacksonValue = new MappingJacksonValue(bean);
        SimpleBeanPropertyFilter filter = SimpleBeanPropertyFilter.filterOutAllExcept("field1", "field3");
        FilterProvider filters = new SimpleFilterProvider().addFilter("SomeBeanFilter", filter);
        jacksonValue.setFilters(filters);
        return jacksonValue;
    }



    @GetMapping("/filteringlist")
    public List<SomeBean> filteringlist(){
        return Arrays.asList(new SomeBean("field1", "field2", "field3"), new SomeBean("field1", "field2", "field3"));
    }
}
