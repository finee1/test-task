package com.example.db;


import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import java.util.Properties;

public final class HibernateUtil {
    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory != null) return sessionFactory;

        String url  = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String pass = System.getenv("DB_PASS");

        Properties props = new Properties();
        props.put("hibernate.connection.driver_class", "org.postgresql.Driver");
        props.put("hibernate.connection.url", url);
        props.put("hibernate.connection.username", user);
        props.put("hibernate.connection.password", pass);

//        props.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        props.put("hibernate.hbm2ddl.auto", "none"); // схему создаём руками
        props.put("hibernate.show_sql", "false");
        props.put("hibernate.format_sql", "false");

        StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .applySettings(props)
                .build();

        sessionFactory = new MetadataSources(registry)
                .addAnnotatedClass(MessageEntity.class) // регистрируем сущность
                .buildMetadata()
                .buildSessionFactory();

        return sessionFactory;
    }

    private HibernateUtil() {}
}
