package com.yaswanth.mobile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yaswanth.mobile.model.Mobile;
@Repository
public interface MobileRepository extends JpaRepository<Mobile, Integer> {

}
