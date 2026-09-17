package com.portafolio.portafolio_backen.rest;

import com.portafolio.portafolio_backen.model.PersonalInfo;
import com.portafolio.portafolio_backen.service.IPersonalInfoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping
public class PersonalInfoTestController {

    private final IPersonalInfoService personalInfoService;

    public PersonalInfoTestController(IPersonalInfoService personalInfoService){
       this.personalInfoService = personalInfoService;
    }

    @GetMapping("/all")
    public List<PersonalInfo> getAllPersonalInfo(){
        return personalInfoService.finAll();
    }

    @GetMapping("/{id}")
    public PersonalInfo getPersonalInfoById(Long id){
        Optional <PersonalInfo> info = personalInfoService.findById(id);
        if (info.isPresent()){
            return info.get();
        }else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"\"Informacion personal no disponible para el ID:\" " +id);
        }
    }

}
