package com.app.ecom.repository;


import com.app.ecom.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//This repository helps in CRUD operations          //table,type of primary key
@Repository
public interface UserRepository extends JpaRepository<User,Long>  {
}
