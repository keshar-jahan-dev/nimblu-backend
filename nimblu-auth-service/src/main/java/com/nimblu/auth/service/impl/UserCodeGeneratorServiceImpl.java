
package com.nimblu.auth.service.impl;

import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.nimblu.auth.service.UserCodeGeneratorService;

@Service
public class UserCodeGeneratorServiceImpl implements UserCodeGeneratorService {

    private final JdbcTemplate jdbcTemplate;

    private static final Map<String, String> PREFIX_MAP = Map.of(
        "CUSTOMER", "NIB",
        "SCHOOL", "SCH",
        "SUPPLIER", "SUP",
        "ADMIN", "ADM"
    );

    private static final Map<String, String> SEQUENCE_MAP = Map.of(
        "CUSTOMER", "nimblu_customer_code_seq",
        "SCHOOL", "nimblu_school_code_seq",
        "SUPPLIER", "nimblu_supplier_code_seq",
        "ADMIN", "nimblu_admin_code_seq"
    );

    public UserCodeGeneratorServiceImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public String generateUserCode(String roleCode) {

        String prefix = PREFIX_MAP.get(roleCode);
        String sequence = SEQUENCE_MAP.get(roleCode);

        if (prefix == null || sequence == null) {
            throw new IllegalArgumentException("Unsupported role: " + roleCode);
        }

        Long nextNumber = jdbcTemplate.queryForObject(
            "SELECT nextval('" + sequence + "')",
            Long.class
        );

        return prefix + String.format("%06d", nextNumber);
    }
}
