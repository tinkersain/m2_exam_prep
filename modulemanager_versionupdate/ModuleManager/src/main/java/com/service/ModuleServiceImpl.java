package com.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Module;
import com.exception.InvalidModuleException;
import com.repository.ModuleRepository;

@Service
public class ModuleServiceImpl implements IModuleService {

    @Autowired
    private ModuleRepository moduleRepository;

    public Module addModule(Module module) {
        return moduleRepository.save(module);
    }

    public Module updateModuleFee(String moduleId, double moduleFee) throws InvalidModuleException {
        Module module = viewModuleById(moduleId);
        module.setModuleFee(moduleFee);
        return moduleRepository.save(module);
    }

    public Module viewModuleById(String moduleId) throws InvalidModuleException {
        return moduleRepository.findById(moduleId)
                .orElseThrow(() -> new InvalidModuleException());
    }

    public List<Module> viewAllModules() {
        return moduleRepository.findAll();
    }

    public Module deleteModule(String moduleId) throws InvalidModuleException {
        Module module = viewModuleById(moduleId);
        moduleRepository.delete(module);
        return module;
    }

}
