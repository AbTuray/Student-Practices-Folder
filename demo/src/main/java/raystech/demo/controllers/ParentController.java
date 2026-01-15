package raystech.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import raystech.demo.model.ParentInformation;
import raystech.demo.service.ParentManager;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/parents/api")
public class ParentController {

    @Autowired
    private ParentManager parentManager;

    @RequestMapping(value = "/add/parent", method = RequestMethod.POST)
    public ResponseEntity<ParentInformation> addParent(@RequestBody ParentInformation newParent) {
        try{
            return ResponseEntity.ok(parentManager.addParent(newParent));
        } catch (Exception e) {
            throw  new RuntimeException("Failed to add parent: " + e.getMessage());
        }
    }

    @RequestMapping(value = "/update/parent/{id}", method = RequestMethod.PUT)
    public ResponseEntity<ParentInformation> updateParent(@PathVariable Long id,@RequestBody ParentInformation updatedDetails) {
        try{
            ParentInformation updatedParent = parentManager.updateParent(id, updatedDetails);
            return ResponseEntity.ok(updatedParent);
        } catch (Exception e) {
            throw  new RuntimeException("Failed to update parent: " + e.getMessage());
        }
    }

    @RequestMapping(value = "/delete/parent/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<?> deleteParent(@PathVariable Long id) {
        try{
            parentManager.deleteParent(id);
            return ResponseEntity.ok("Parent deleted successfully");
        } catch (Exception e) {
            throw  new RuntimeException("Failed to delete parent: " + e.getMessage());
        }
    }

    @RequestMapping(value = "/get/parent/{id}", method = RequestMethod.GET)
    public ResponseEntity<ParentInformation> getParentById(@PathVariable Long id) {
        try{
            ParentInformation parent = parentManager.getParentById(id);
            return ResponseEntity.ok(parent);
        } catch (Exception e) {
            throw  new RuntimeException("Failed to retrieve parent: " + e.getMessage());
        }
    }

    @RequestMapping(value = "/list/parents", method = RequestMethod.GET)
    public ResponseEntity<List<ParentInformation>> getAllParents(){
        try{
            return ResponseEntity.ok(parentManager.listAllParents());
        } catch (Exception e) {
            throw  new RuntimeException("Failed to retrieve parents: " + e.getMessage());
        }
    }
}
