package com.quicklink.core;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IdemRepo extends JpaRepository<IdempotencyKey, String> {}
