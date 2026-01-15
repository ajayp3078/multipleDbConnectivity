package com.multipleDBconnectivity.userDB.repository;

import com.multipleDBconnectivity.userDB.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

}
