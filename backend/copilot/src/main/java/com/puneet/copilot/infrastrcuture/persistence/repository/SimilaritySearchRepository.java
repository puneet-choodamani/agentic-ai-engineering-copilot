package com.puneet.copilot.infrastrcuture.persistence.repository;


import com.puneet.copilot.shared.dto.SearchResult;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public class SimilaritySearchRepository {


    private final JdbcTemplate jdbcTemplate;

    public SimilaritySearchRepository( JdbcTemplate jdbcTemplate ) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public List<SearchResult> search( String repositoryId, float[] embedding ) {

        String vectorString = Arrays.toString(embedding).replace(" ", "");

        String sql = """ 
                SELECT file_Path, embedding <=> ?::vector AS score, content
                FROM code_chunks 
                WHERE repository_id =?
                ORDER BY score 
                LIMIT 5 
                """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) ->
                        new SearchResult(
                                rs.getString("file_path"),
                                rs.getDouble("score"),
                                rs.getString("content")
                        ),
                vectorString,
                repositoryId
        );
    }

    }

