package raystech.demo.service;

import org.springframework.stereotype.Service;
import raystech.demo.model.ParentInformation;

import java.util.List;

@Service
public interface ParentService {

    ParentInformation addParent(ParentInformation parentInformation);

    ParentInformation updateParent(Long id, ParentInformation parentInformation);

    void deleteParent(Long id);

    ParentInformation getParentById (Long id);

    List<ParentInformation> listAllParents ();
}
