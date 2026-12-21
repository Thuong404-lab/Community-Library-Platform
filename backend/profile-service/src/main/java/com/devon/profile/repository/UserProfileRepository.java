package com.devon.profile.repository;

import org.springframework.data.neo4j.repository.Neo4jRepository;

import entity.UserProfile;

import java.util.Optional;

public interface UserProfileRepository extends Neo4jRepository<UserProfile, String> {
    Optional<UserProfile> findByUserId(String useId);
}
