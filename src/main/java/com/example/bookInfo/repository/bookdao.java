package com.example.bookInfo.repository;

import com.example.bookInfo.entity.bookentity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface bookdao  extends JpaRepository<bookentity, Long> {

    // so JPA defines set of method for databases like update , save , find , cread , delete
    // we can also define custom queries method inside it
  //  Optional<bookentity> findByBookName(String o);
    Optional<bookentity> findByBookname(String o);

    //@Query("SELECT P FROM BOOKeNTITY WHERE UHJBJ")
   // Optional<bookentity> findByBookAuthorname(String o);
}
