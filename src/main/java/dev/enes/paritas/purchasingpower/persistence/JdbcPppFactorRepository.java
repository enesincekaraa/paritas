package dev.enes.paritas.purchasingpower.persistence;

import dev.enes.paritas.purchasingpower.application.PppFactorRepository;
import dev.enes.paritas.purchasingpower.domain.PppFactor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JdbcPppFactorRepository implements PppFactorRepository {


    private static final String FIND_BY_COUNTRY_AND_YEAR = """
            select country_code, year, value
            from ppp_factor
            where country_code = :countryCode
              and year = :year
            """;

    private static final String UPSERT = """
            insert into ppp_factor (country_code, year, value)
            values (:countryCode, :year, :value)
            on conflict (country_code, year)
            do update set value = excluded.value
            """;

    private final JdbcClient jdbcClient;

    public JdbcPppFactorRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }


    @Override
    public Optional<PppFactor> find(String countryCode, int year) {
        return jdbcClient.sql(FIND_BY_COUNTRY_AND_YEAR)
                .param("countryCode",countryCode)
                .param("year",year)
                .query((resultSet,rowNumber)-> new PppFactor(
                        resultSet.getString("country_code"),
                        resultSet.getInt("year"),
                        resultSet.getBigDecimal("value")
                )).optional();
    }

    @Override
    public void save(PppFactor factor) {
        jdbcClient.sql(UPSERT)
                .param("countryCode", factor.countryCode())
                .param("year", factor.year())
                .param("value", factor.value())
                .update();
    }
}
