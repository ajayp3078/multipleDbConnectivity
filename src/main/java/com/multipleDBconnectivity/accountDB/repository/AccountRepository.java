package com.multipleDBconnectivity.accountDB.repository;

import com.multipleDBconnectivity.accountDB.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account,Long> {

}
