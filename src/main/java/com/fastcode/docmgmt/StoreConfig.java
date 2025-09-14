 package com.fastcode.docmgmt;
 
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
 
 @Configuration
 @EnableJpaRepositories(basePackages = {"com.fastcode.docmgmt", "org.springframework.versions"})
 public class StoreConfig {
    
 }
