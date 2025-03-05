package com.example.music_springboot.Service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import javax.sql.DataSource;
import java.util.List;
import java.util.Map;

@Service
public class SongsInfoService {
    private final JdbcTemplate jdbcTemplate;

    public SongsInfoService(DataSource hiveDataSource) {
        this.jdbcTemplate = new JdbcTemplate(hiveDataSource);
    }

    public List<Map<String, Object>> getAllSongs() {
        return jdbcTemplate.queryForList("SELECT * FROM songs_info LIMIT 10");
    }
}

