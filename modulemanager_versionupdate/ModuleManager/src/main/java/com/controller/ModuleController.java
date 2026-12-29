package com.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.entity.Module;
import com.exception.InvalidModuleException;
import com.service.IModuleService;

@RestController
public class ModuleController {

    @Autowired
    private IModuleService moduleService;

    @PostMapping("/addModule")
    public ResponseEntity<Module> addModule(@RequestBody Module module) {
        return new ResponseEntity<>(moduleService.addModule(module), HttpStatus.OK);
    }

    @PutMapping("/updateModuleFee/{moduleId}/{moduleFee}")
    public ResponseEntity<Module> updateModuleFee(@PathVariable String moduleId, @PathVariable double moduleFee) throws InvalidModuleException {
        return new ResponseEntity<>(moduleService.updateModuleFee(moduleId, moduleFee), HttpStatus.OK);
    }

    @GetMapping("/viewModuleById/{moduleId}")
    public ResponseEntity<Module> viewModuleById(@PathVariable String moduleId) throws InvalidModuleException {
        return new ResponseEntity<>(moduleService.viewModuleById(moduleId), HttpStatus.OK);
    }

    @GetMapping("/viewAllModules")
    public ResponseEntity<List<Module>> viewAllModules () {
        return new ResponseEntity<>(moduleService.viewAllModules(), HttpStatus.OK);
    }

    @DeleteMapping("/deleteModule/{moduleId}")
    public ResponseEntity<Module> deleteModule(@PathVariable String moduleId) throws InvalidModuleException {
        return new ResponseEntity<>(moduleService.deleteModule(moduleId), HttpStatus.OK);
    }
}
