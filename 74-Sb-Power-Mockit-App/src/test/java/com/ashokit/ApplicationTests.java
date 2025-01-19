package com.ashokit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.powermock.api.mockito.PowerMockito;
import org.springframework.boot.test.context.SpringBootTest;

import com.ashokit.dao.UserDao;
import com.ashokit.dao.UserDaoImpl;
import com.ashokit.service.UserService;

@SpringBootTest
class ApplicationTests {

	@Test
	public void testGetByUserId() {
		UserDao mock = PowerMockito.mock(UserDao.class);
		
		PowerMockito.when(mock.findNameById(101)).thenReturn("Nick");
		PowerMockito.when(mock.findNameById(102)).thenReturn("Smith");
		
		UserService service=new UserService(mock);
		String name = service.getNameByUserId(101);
		assertEquals("Nick", name);
	}
	
	@Test
	public void testGetEmailByUserId() {
		UserDaoImpl mock = PowerMockito.mock(UserDaoImpl.class);
		PowerMockito.when(mock.findEmailById(101)).thenCallRealMethod();
		
		UserService service=new UserService(mock);
		String email = service.getEmailByUserId(101);
		assertEquals("Johan.k@gmail.com", email);
	}

	@Test
	public void testDoProcess() {
		UserService mock = Mockito.mock(UserService.class);
		try {
			PowerMockito.doNothing().when(mock,"PushMessageKafkaTopik",anyString());
			mock.doProcess();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	@Test
	public void testDoWorkWithPrivateMethodMock() throws Exception {
		UserService service=new UserService();
		UserService spy = Mockito.spy(service);
		PowerMockito.doReturn("TEST MSG").when(spy,"fprmateMsg","test Msg");
		String formatedMsg=service.doWork("test Msg");
		assertEquals("TEST MSG", formatedMsg);
		
	}
}
