package com.ashokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;

import com.ashokit.model.User;

import springfox.documentation.swagger2.annotations.EnableSwagger2;

@SpringBootApplication
@EnableSwagger2
public class Application {
	
	@Bean
	JedisConnectionFactory jdisConnectionFactory() {
		JedisConnectionFactory jcf=new JedisConnectionFactory();
//		jcf.setHostName(null);
//		jcf.setPassword(null);
//		jcf.setPort(0);
		return jcf;
		
	}
	
	@Bean
	RedisTemplate<String, User> redisTemplate(){
		RedisTemplate<String, User> redisTemplate=new RedisTemplate<>();
		redisTemplate.setConnectionFactory(jdisConnectionFactory());
		return redisTemplate;
	}
	
	 @Bean
	    HashOperations<String, String, User> hashOperations(RedisTemplate<String, User> redisTemplate) {
	        return redisTemplate.opsForHash();
	    }

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
		System.out.println("63-SB-Redis-Cache-App.Class---> Running");
	}

}
