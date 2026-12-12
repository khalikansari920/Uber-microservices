package org.example.uberreviewservice.repository;

import org.example.uberreviewservice.models.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DriverRepository extends JpaRepository<Driver, Long> {

//    //when using raw sql query (when nativeQeury=true) then use the snake_case (or actual name of the column in the table)
//    //sql query ,error is thrown at the runtime , thats why we avoid using sql
//    @Query(nativeQuery = true , value= "SELECT * FROM  Driver WHERE id= :id AND license_number=:license")
//    Driver rawFindByIdAndLicence(long id,String license);
//
//    //when using hql query (when nativeQeury=false) , use the exact name mentioned in the java class
//    //hibernate query , error is thrown at compile time so its better
//    @Query("FROM Driver as d WHERE id= :id AND licenseNumber=:l")
//    Driver hqlRawFindByIdAndLicence(long id, String l);

    //get all the drivers by their is mentioned in array through batch query
    List<Driver> findAllByIdIn(List<Long> driverIds);
}
