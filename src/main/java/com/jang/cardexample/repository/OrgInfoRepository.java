package com.jang.cardexample.repository;

import com.jang.cardexample.entity.OrgInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrgInfoRepository extends JpaRepository<OrgInfo, String> {
}
