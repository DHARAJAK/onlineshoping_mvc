package org.onlineshopping.config;

import java.util.Locale;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.onlineshopping.cartdao.CartDao;
import org.onlineshopping.cartdao.CartDaoImpl;
import org.onlineshopping.categorydao.CategoryDao;
import org.onlineshopping.categorydao.CategoryDaoImpl;
import org.onlineshopping.productdao.ProductDao;
import org.onlineshopping.productdao.ProductDaoImpl;
import org.onlineshopping.userdao.UserDao;
import org.onlineshopping.userdao.UserDaoImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.web.servlet.LocaleResolver;
//import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.CookieLocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@org.springframework.context.annotation.Configuration
@EnableWebMvc
@ComponentScan(basePackages = "org.onlineshopping.controllers")
public class AppConfigurator implements WebMvcConfigurer {

	@Bean
	public ViewResolver viewResolver() {

		InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
		viewResolver.setPrefix("/WEB-INF/views/");
		viewResolver.setSuffix(".jsp");

		return viewResolver;

	}

	@Bean
	public Configuration hibernateConfiguration() {

		Configuration hibernateConfiguration = new Configuration();
		hibernateConfiguration.configure("hibernate.cfg.xml");
		return hibernateConfiguration;
	}

	@Bean
	public SessionFactory hibernateFactory(Configuration hibernateConfiguration) {
		return hibernateConfiguration.buildSessionFactory();
	}

	@Bean
	public UserDao getUserDao() {
		return new UserDaoImpl();
	}

	@Bean
	public CategoryDao getCategoryDao() {
		return new CategoryDaoImpl();
	}

	@Bean
	public ProductDao getProductDao() {
		return new ProductDaoImpl();
	}

	@Bean
	public CartDao getProductCart() {
		return new CartDaoImpl();
	}

	@Bean
	public LocaleResolver localeResolver() {
		return new CookieLocaleResolver();
	}

	@Bean
	public LocaleChangeInterceptor localeInterceptor() {
		LocaleChangeInterceptor interceptor = new LocaleChangeInterceptor();
		interceptor.setParamName("language");
		return interceptor;
	}

	@Bean
	public ResourceBundleMessageSource messageSource() {
		ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();

		messageSource.setBasename("messages");
		messageSource.setDefaultLocale(Locale.ENGLISH);

		messageSource.setUseCodeAsDefaultMessage(true);

		return messageSource;

	}

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(localeInterceptor());
	}

}
