package com.puneet.copilot.infrastrcuture.persistence.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Arrays;

@Repository
public class VectorRepository {

    private final JdbcTemplate jdbcTemplate;

    public VectorRepository( JdbcTemplate jdbcTemplate ) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void updateEmbedding(String chunkId, float [] embedding){

        String vectorString =Arrays.toString(embedding).replace(" ","");

        jdbcTemplate.update(
                """
                        UPDATE code_chunks
                        SET embedding = CAST (? AS vector)
                        WHERE id = ?
                        """,
                vectorString,
                chunkId);

      int ans=  jdbcTemplate.queryForObject(
                """
                SELECT vector_dims(embedding)
                FROM code_chunks
                WHERE id = ?
                """,
                Integer.class,
                chunkId
        );

      System.out.println("Expected :" + ans);

        System.out.println(
                "Embedding Length = " +
                        embedding.length);

        System.out.println(
                vectorString.substring(0, 200));
    }
}
