
package com.AppliBanque.Appli.infrastructure.driven.jdbc;

import com.AppliBanque.Appli.domain.model.Client;
import com.AppliBanque.Appli.domain.model.Id;
import com.AppliBanque.Appli.domain.model.Client.Name;
import com.AppliBanque.Appli.domain.port.ClientRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
@Slf4j
public class JdbcRepository implements ClientRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public JdbcRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<Client> MAPPER = (rs, rowNum) ->
            new Client(
                    new Id(rs.getString("id")),
                    new Name(rs.getString("firstName")),
                    new Name(rs.getString("lastName"))
            );

    @Override
    public List<Client> findAll() {
        log.debug("FindAll");

        return jdbcTemplate.query(
                """
                SELECT id, "firstName", "lastName"
                FROM client
                """,
                MAPPER
        );
    }

    @Override
    public Client save(Client newClient) {

        jdbcTemplate.update(
                """
                INSERT INTO client (id, "firstName", "lastName")
                VALUES (:id, :firstName, :lastName)
                ON CONFLICT (id) DO NOTHING
                """,
                Map.of(
                        "id", newClient.id().value(),
                        "firstName", newClient.firstName().value(),
                        "lastName", newClient.lastName().value()
                )
        );

        return newClient;
    }

    @Override
    public boolean existsBy(Name firstName, Name lastName) {

        Integer exists = jdbcTemplate.queryForObject(
                """
                SELECT COUNT(*)
                FROM client
                WHERE lower("firstName") = lower(:firstName)
                  AND lower("lastName") = lower(:lastName)
                """,
                Map.of(
                        "firstName", firstName.value(),
                        "lastName", lastName.value()
                ),
                Integer.class
        );

        return exists != null && exists > 0;
    }

    @Override
    public boolean existsById(Id ownerId) {
        Integer exists = jdbcTemplate.queryForObject(
                """
                SELECT COUNT(*)
                FROM client
                WHERE "id" = :ownerId
                """,
                Map.of("ownerId", ownerId.value()),
                Integer.class
                );
        return exists == null || exists <= 0;
    }

}
