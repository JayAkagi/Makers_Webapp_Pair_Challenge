package com.makers.makersbnb.repository;

import com.makers.makersbnb.model.Staff;
import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface StaffRepository extends CrudRepository<Staff, Long> {
    public List<Staff> findByName(String name);
}
