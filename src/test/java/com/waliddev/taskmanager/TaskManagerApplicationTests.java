package com.waliddev.taskmanager;


import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

@Testcontainers
@SpringBootTest(properties = "app.jwt.secret=404E635266556A586E3272346568782F413F4428472B4B6250645367566B5970")
public class TaskManagerApplicationTests {


    // container {
    @Container
    @ServiceConnection
    public  static PostgreSQLContainer<?> postgres =  new PostgreSQLContainer(DockerImageName.parse("postgres:16-alpine"));

        
@Test void contextLoads() {}
}

