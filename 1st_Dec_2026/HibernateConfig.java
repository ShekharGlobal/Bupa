package com.bupa.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.example.basic.annotation.Employee;

public class HibernateConfig {

	private static final SessionFactory sessionFactory = buildSessionFactory();

	private static SessionFactory buildSessionFactory() {

		Configuration config = new Configuration();

		config.setProperty("hibernate.hbm2ddl.auto", "update");

		config.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");

		config.setProperty("hibernate.connection.url", "jdbc:mysql://localhost:3306/bupadb");

		config.setProperty("hibernate.connection.username", "root");

		config.setProperty("hibernate.connection.password", "root");

		config.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");

		config.setProperty("hibernate.show_sql", "true");

		config.setProperty("hibernate.format_sql", "true");

		// Register annotated entity class
		config.addAnnotatedClass(com.example.basic.annotation.Employee.class);

		return config.buildSessionFactory();
	}

	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
}