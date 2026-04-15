package cn.bugstack.ai.config;

import com.zaxxer.hikari.HikariDataSource;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.util.Objects;

@Configuration
public class DataSourceConfig {

    @Bean("mysqlDataSource")
    @Primary
    // 【关键魔法】自动将 spring.datasource.mysql.hikari 下的所有配置绑定到这个返回的对象上！
    @ConfigurationProperties(prefix = "spring.datasource.mysql.hikari")
    public HikariDataSource mysqlDataSource(@Value("${spring.datasource.mysql.driver-class-name}") String driverClassName,
                                            @Value("${spring.datasource.mysql.url}") String url,
                                            @Value("${spring.datasource.mysql.username}") String username,
                                            @Value("${spring.datasource.mysql.password}") String password) {
        HikariDataSource dataSource = new HikariDataSource();
        // 基础属性仍然需要手动设，因为它们不在 hikari 前缀下
        dataSource.setDriverClassName(driverClassName);
        dataSource.setJdbcUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        // ⚠️ 删除了所有手工 setMaximumPoolSize、setMaxLifetime、setPoolName 的代码！
        // Spring Boot 会自动扫描 YAML 里的 hikari.* 配置并调用对应的 setter 方法。
        return dataSource;
    }

    @Bean("pgVectorDataSource")
    // 同理，自动绑定 PG 的 hikari 配置
    @ConfigurationProperties(prefix = "spring.datasource.pgvector.hikari")
    public HikariDataSource pgVectorDataSource(@Value("${spring.datasource.pgvector.driver-class-name}") String driverClassName,
                                               @Value("${spring.datasource.pgvector.url}") String url,
                                               @Value("${spring.datasource.pgvector.username}") String username,
                                               @Value("${spring.datasource.pgvector.password}") String password) {
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setDriverClassName(driverClassName);
        dataSource.setJdbcUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        // 针对 PG 特殊的基础配置可以在这里保留（如果 YAML 里没有的话）
        dataSource.setInitializationFailTimeout(1);
        return dataSource;
    }

    // --- 下面的 Mybatis 和 JdbcTemplate 配置保持不变 ---

    @Bean("sqlSessionFactory")
    public SqlSessionFactoryBean sqlSessionFactory(@Qualifier("mysqlDataSource") DataSource mysqlDataSource) throws Exception {
        SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
        sqlSessionFactoryBean.setDataSource(mysqlDataSource);
        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        sqlSessionFactoryBean.setConfigLocation(resolver.getResource("classpath:/mybatis/config/mybatis-config.xml"));
        sqlSessionFactoryBean.setMapperLocations(resolver.getResources("classpath:/mybatis/mapper/*.xml"));
        return sqlSessionFactoryBean;
    }

    @Bean("sqlSessionTemplate")
    public SqlSessionTemplate sqlSessionTemplate(@Qualifier("sqlSessionFactory") SqlSessionFactoryBean sqlSessionFactory) throws Exception {
        return new SqlSessionTemplate(Objects.requireNonNull(sqlSessionFactory.getObject()));
    }

    @Bean("pgVectorJdbcTemplate")
    public JdbcTemplate pgVectorJdbcTemplate(@Qualifier("pgVectorDataSource") DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}