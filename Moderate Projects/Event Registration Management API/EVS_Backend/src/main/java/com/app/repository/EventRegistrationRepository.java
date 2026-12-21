package com.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.model.EventRegistration;

public interface EventRegistrationRepository extends JpaRepository<EventRegistration, Integer> {

}
