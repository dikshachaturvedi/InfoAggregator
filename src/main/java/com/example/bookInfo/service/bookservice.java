package com.example.bookInfo.service;

import com.example.bookInfo.ModelConverterDto;
import com.example.bookInfo.entity.bookentity;
import com.example.bookInfo.repository.bookdao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Optional;

@Service
public class bookservice {
    @Autowired
    bookdao b;

    @Autowired
    WebClient webClient; // Bean configure karna padega

    public  bookentity fetchbook(String name){
     Optional<bookentity>  getb =    b.findByBookname(name);
     if(getb.isPresent()){
       return  getb.get();
     }else{
         // 1. Prepare URL (remove extra quotes)
         String url = "https://www.googleapis.com/books/v1/volumes?q=" + name;

         // 2. Call external API
        ModelConverterDto response = webClient.get()
                 .uri(url)
                 .retrieve()
                 .bodyToMono(ModelConverterDto.class)
                 .block();

         // 3. Map API response to entity
         bookentity be = new bookentity();
         be.setBookname(name);
         be.setBookid("jn"); // from API
         be.setAuthname("diksha"); // map author

         // 4. Save in DB
         b.save(be);

         return be;
     }

     }
}
