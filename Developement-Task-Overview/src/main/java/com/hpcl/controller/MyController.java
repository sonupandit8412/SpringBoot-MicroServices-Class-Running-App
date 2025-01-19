package com.hpcl.controller;

import java.net.http.HttpResponse;
import java.util.Hashtable;

import javax.naming.AuthenticationException;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.hpcl.model.Authenticate;
import com.hpcl.service.CaLoginService;



@Controller
public class MyController {

	
		@Value("${CA.APP_ID}")
		private String APPID;
		@Value("${CA.APPKEY}")
		private String APP_KEY;
		@Value("${CA.GOBALKEY}")
		private String GLOBAL_KEY;
		@Value("${CA.SSOLogout}")
		private String ssoLogoutUrl;
		@Value("${CA.SSOURL}")
		private String ssoUrl;
		@Value("${CA.loginurl}")
		private String loginurl;

		@Value("${app.ldap.url}")
		private String ldap;
		
//		@Value("${mobile.view.key}")
//		private String mobileKey;
		
		
		private String applicationId;
		private String reqTime;
		private String version;

		private String empno;
		private String time_salt;

		public String getEmpno() {
			return empno;
		}

		public String getTime_salt() {
			return time_salt;
		}

		public String getSsoUrl() {
			return ssoUrl;
		}
		
		@Autowired
		private CaLoginService dao;
		
		@Autowired
	    HttpSession httpSession;
		
		
		
		@GetMapping("/login")
		public String loginPage(Model model, String error,HttpSession session) {
			model.addAttribute("authenticate", new Authenticate());
			
			
			
//			System.err.println("**********login**********");
			if (error != null) {
				model.addAttribute("message", error);
			}
			return "login";//redirect:/CAlogin
		}
		
		@GetMapping("/home2")
		public String ssoResponseHome(Model model, RedirectAttributes redirectAttrs, HttpServletRequest request) {
			
			String referrer = request.getHeader("referer");
			System.out.println("referrer=" + referrer);
			try {
			empno = request.getParameter("empno");
			time_salt = request.getParameter("salt");
			System.out.println("before decrupt*=" + time_salt);
			String enctsalt = time_salt;
			
			 
			empno = com.toml.dp.util.AES128Bit.decrypt(empno, APP_KEY);
			time_salt = com.toml.dp.util.AES128Bit.decrypt(time_salt, APP_KEY);
			System.out.println("after decript " + time_salt);
			enctsalt = enctsalt + "#~#~" + time_salt + "#~#~" + "Y";
			Authenticate authenticate = new Authenticate();
			authenticate.setUsername(empno);
			authenticate.setPassword(enctsalt);
			model.addAttribute("authenticate", authenticate);
			model.addAttribute("ca", "Y");
			}
			catch(Exception e) {
				System.out.println("Exception:"+e);
			}
			return "login";
		}
		
		@RequestMapping(value = "/authresponse", method = RequestMethod.GET)
		public String ssoResponse(Model model, RedirectAttributes redirectAttrs, HttpServletRequest request) {
			String referrer = request.getHeader("referer");
			System.out.println("referrer=" + referrer);
			try {
			empno = request.getParameter("empno");
			time_salt = request.getParameter("salt");
			System.out.println("before decrupt=" + time_salt);
			String enctsalt = time_salt;
			// commenting this two lines for login 
			empno = com.toml.dp.util.AES128Bit.decrypt(empno, APP_KEY);
			time_salt = com.toml.dp.util.AES128Bit.decrypt(time_salt, APP_KEY);
			System.out.println("after decript " + time_salt);
			enctsalt = enctsalt + "#~#~" + time_salt + "#~#~" + "Y";
			Authenticate authenticate = new Authenticate();
			authenticate.setUsername(empno);
			authenticate.setPassword(enctsalt);
			model.addAttribute("authenticate", authenticate);
			model.addAttribute("ca", "Y");
			}
			catch(Exception e) {
				System.out.println("Exception:"+e);
			}
			return "login";
		}
		
		

		@GetMapping({ "/logoff" })
		private String logoffPage(Model model, HttpSession session, HttpServletRequest request) {
			final String referer = request.getHeader("referer");
			// LegalUserzn usr = (LegalUserzn) session.getAttribute("usr");
			System.out.println(" -----  User Logoff  !!! " + model);
			// logger.info("LCMS User Logged out:" + usr.getUserid() + ":" + new Date());
			Authenticate authenticate = new Authenticate("", "");
			model.addAttribute("authenticate", authenticate);
			//session.invalidate();
			//return "logout";
			return "redirect:"+ssoLogoutUrl ;
		}

		@GetMapping("/logout") 
		private String logout(Model model, HttpSession session, HttpServletRequest request) {
  			System.out.println(" -----  User Logout new test  !!! " + model);
 			Authenticate authenticate = new Authenticate("", "");
			model.addAttribute("authenticate", authenticate);
//			session.invalidate();
		//	response.setCookie("JSESSIONID", "", 0);
 			System.out.println("redirect:" + ssoLogoutUrl + "?redirect_url=" + loginurl);
			return "redirect:"+ssoLogoutUrl ;

		 
		}
		
		@GetMapping({ "/logoutsuccess" })
		private String logoutsuccess(Model model, HttpSession session, HttpServletRequest request) {
			final String referer = request.getHeader("referer");
			// LegalUserzn usr = (LegalUserzn) session.getAttribute("usr");
			System.out.println(" -----  User Logout new  !!! " + model);
			// logger.info("LCMS User Logged out:" + usr.getUserid() + ":" + new Date());
			Authenticate authenticate = new Authenticate("", "");
			model.addAttribute("authenticate", authenticate);
//			session.invalidate();
			// return "login";
			//return "redirect:login";
			//return "logout";//"redirect:" + ssoLogoutUrl + "?redirect_url=" + loginurl;
			
			//return "redirect:" + ssoLogoutUrl + "?redirect_url=" + loginurl;
			return "redirect:" + ssoLogoutUrl ;
			

		}
		@GetMapping("/unauthrise")
		public String unauthrise(Model model, String error) {
			if (error != null) {
				model.addAttribute("message", error);
			}
			//return "unauthpage";
			//return "redirect:" + ssoLogoutUrl + "?redirect_url=" + loginurl;
			return "redirect:" + ssoLogoutUrl ;

		}

		public boolean doEmployeeADSAuth(String user, String passwd) {
			boolean authenticated = false;
			String INITCTX = "com.sun.jndi.ldap.LdapCtxFactory";
			DirContext ctx = null;
			try {
				Hashtable<Object, Object> env = new Hashtable<>();
				env.put("java.naming.factory.initial", INITCTX);
				env.put("java.naming.provider.url", this.ldap);
				env.put("java.naming.security.authentication", "simple");
				env.put("java.naming.security.principal", "hpcl\\" + user);
				env.put("java.naming.security.credentials", passwd);
				ctx = new InitialDirContext(env);
				ctx.close();
				
				authenticated = true;
				
				
			} catch (AuthenticationException e2) {
				e2.printStackTrace();
				authenticated = false;

			} catch (Exception e3) {
				e3.printStackTrace();
				authenticated = false;
			}
			return authenticated;
		}


}
