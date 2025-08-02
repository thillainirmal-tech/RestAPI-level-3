package com.restapi.SocialMediaApplication.VisioningController;

import com.restapi.SocialMediaApplication.util.Name;
import com.restapi.SocialMediaApplication.util.PersonV1;
import com.restapi.SocialMediaApplication.util.PersonV2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VisioningController {
    @GetMapping("v1/person")
    public PersonV1 getFirstperson(){
        return new PersonV1("charlie");
    }

    @GetMapping("v2/person")
    public PersonV2 getSecondperson(){
        return new PersonV2(new Name("joer"," ram"));
    }
    @GetMapping(path="/person",params = "version=1")
    public PersonV1 getThirdperson(){
        return new PersonV1("joer ram");
    }

    @GetMapping(path="/person",params="version=2")
    public PersonV2 getSecondpersonpara(){
        return new PersonV2(new Name("joer"," ram"));
    }




}
