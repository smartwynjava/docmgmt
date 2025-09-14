package com.fastcode.docmgmt;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.content.fs.config.EnableFilesystemStores;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@ComponentScan("com.fastcode.docmgmt")
@EntityScan(basePackages = {"com.fastcode.docmgmt.emailapi.domain.model", "com.fastcode.docmgmt.domain.model", "com.fastcode.docmgmt.emailbuilder.domain.model"})
@EnableJpaRepositories(basePackages = {"com.fastcode.docmgmt","org.springframework.versions"})
@EnableFilesystemStores
//@EnableJpaRepositories(basePackages = {"com.fastcode.docmgmt.emailapi.domain.irepository", "com.fastcode.docmgmt.domain.irepository", "com.fastcode.docmgmt.emailbuilder.domain.irepository"})
public class EnableDocmgmtAutoConfiguration {
}
