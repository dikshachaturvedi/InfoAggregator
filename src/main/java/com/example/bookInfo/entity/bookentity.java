package com.example.bookInfo.entity;

import com.fasterxml.jackson.annotation.JsonGetter;
import jakarta.persistence.*;

@Entity

@Table(name ="bookinfo")

public class bookentity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id ;

    @Column(name = "bookid")
   private String bookid ;

    @Column(name = "bookname")
    private String bookname;
    @Column(name="authname")
    private String authname ;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBookid() {
        return bookid;
    }

    public void setBookid(String bookid) {
        this.bookid = bookid;
    }

    public String getBookname() {
        return bookname;
    }

    public void setBookname(String bookname) {
        this.bookname = bookname;
    }

    public String getAuthname() {
        return authname;
    }

    public void setAuthname(String authname) {
        this.authname = authname;
    }
}
