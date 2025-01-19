package com.hpcl.config;

import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.hpcl.model.UserSession;
import com.hpcl.service.CaLoginService;




@Component
public class AuthProvider implements AuthenticationProvider {
	Logger logger = LoggerFactory.getLogger(AuthProvider.class);

	
	@Autowired
	private CaLoginService dao;
	
	private final UserSession userSession;

    @Autowired
    public AuthProvider(UserSession userSession) {
        this.userSession = userSession;
    }

	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
		System.out.println(" ::::::  autheticate() method CALLED !!! ");
		String username = authentication.getName();
		String passcode = authentication.getCredentials().toString();
		
 		
		String encpass = new BCryptPasswordEncoder().encode(passcode);
		encpass = new BCryptPasswordEncoder().encode(passcode);
		System.out.println("Pass Code : "+passcode);
		System.out.println("encpass "+encpass);
		String isItfromCA = "";
		String[] xslt;
		String tsalt = "";
		boolean ldapAuth = false;
		if (passcode.contains("#~#~")) {
			System.out.println("inside 123");
			xslt = passcode.split("#~#~");
			isItfromCA = xslt[2];
			ldapAuth = true;
			tsalt = xslt[1];
		}
		
		
	/*	
		if (isItfromCA.equalsIgnoreCase("Y")) {
			ldapAuth = true;
			DateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
			String currentTime = dateFormat.format(Calendar.getInstance().getTime());
			if (Math.abs(Long.valueOf(currentTime) - Long.valueOf(tsalt)) > 15) {
				throw new BadCredentialsException(" Response Timed Out  !!! ");
			}
		} else {
			ldapAuth = false;
		}
		*/
 		ldapAuth = true;
		if (ldapAuth) { // & dbAuth
			System.out.println("in authProvider user=" + username);
			userSession.setUserId(username);
			List<GrantedAuthority> grantedAuths = new ArrayList<>();
			String role="Normaluser";
			try {
				if(dao.getAdminUser(username)) {
					role="Admin";
				}
				else {
					
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			grantedAuths.add(new SimpleGrantedAuthority(role));
			final UserDetails principal = new org.springframework.security.core.userdetails.User(username, passcode,
					grantedAuths);
			System.out.println("UserDetails principal");
 			return new UsernamePasswordAuthenticationToken(principal, passcode, grantedAuths);

		} else {

			logger.info("Invalid UserID/Password:" + new Date());
//			System.out.println("Invalid UserID/Password:");
			throw new BadCredentialsException("Invalid UserID/Password ");
		}

	}

	@Override
	public boolean supports(Class<?> authentication) {
		System.out.println(
				":::::::  supports() method  CALLED !!! :::::::: " + authentication.equals(AuthProvider.class));
		return true;
	}

	@Bean
	public BCryptPasswordEncoder bCryptPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
