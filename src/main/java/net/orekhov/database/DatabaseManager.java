package net.orekhov.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import java.util.Properties;
import java.util.UUID;

public class DatabaseManager {
    private static SessionFactory sessionFactory;
    private static HikariDataSource dataSource;

    public static void initialize() {
        try {
            HikariConfig config = new HikariConfig();
            config.setJdbcUrl("jdbc:postgresql://localhost:5432/minecraft");
            config.setUsername("postgres");
            config.setPassword("password");
            config.setMaximumPoolSize(10);
            dataSource = new HikariDataSource(config);

            Configuration configuration = new Configuration();
            configuration.addAnnotatedClass(MessageEntity.class);
            
            Properties props = new Properties();
            props.setProperty("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
            props.setProperty("hibernate.hbm2ddl.auto", "update");
            props.setProperty("hibernate.show_sql", "false");
            configuration.setProperties(props);
            configuration.getProperties().put("hibernate.connection.datasource", dataSource);

            ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                    .applySettings(configuration.getProperties()).build();
            sessionFactory = configuration.buildSessionFactory(serviceRegistry);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveMessage(UUID playerUuid, String text) {
        if (sessionFactory != null) {
            try (var session = sessionFactory.openSession()) {
                var transaction = session.beginTransaction();
                session.persist(new MessageEntity(playerUuid, text));
                transaction.commit();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
        if (dataSource != null) {
            dataSource.close();
        }
    }
}