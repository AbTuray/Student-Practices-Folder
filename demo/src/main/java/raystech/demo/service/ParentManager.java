package raystech.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import raystech.demo.model.ParentInformation;
import raystech.demo.repositories.ParentInfoRepo;

import java.util.List;

@Service
public class ParentManager implements ParentService{

    @Autowired
    private ParentInfoRepo parentInfoRepo;

    @Override
    public ParentInformation addParent(ParentInformation parentInformation) {
        return parentInfoRepo.save(parentInformation);
    }

    @Override
    public ParentInformation updateParent(Long id, ParentInformation parentInformation) {
        ParentInformation parent = parentInfoRepo.findById(id).orElseThrow(()-> new RuntimeException("Parent not found"));
        // Update fields
        parent.setFirstName(parentInformation.getFirstName());
        parent.setLastName(parentInformation.getLastName());
        parent.setAddress(parentInformation.getAddress());
        parent.setEmail(parentInformation.getEmail());
        parent.setPhoneNumber(parentInformation.getPhoneNumber());
        parent.setGender(parentInformation.getGender());
        return parentInfoRepo.save(parent);
    }

    @Override
    public void deleteParent(Long id) {
        parentInfoRepo.deleteById(id);
    }

    @Override
    public ParentInformation getParentById(Long id) {
        return parentInfoRepo.findById(id).orElseThrow(()-> new RuntimeException("Parent not found"));
    }

    @Override
    public List<ParentInformation> listAllParents() {
        return parentInfoRepo.findAll();
    }
}
