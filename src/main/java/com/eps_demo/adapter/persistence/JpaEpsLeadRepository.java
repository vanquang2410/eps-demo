package com.eps_demo.adapter.persistence;


import com.eps_demo.adapter.persistence.entity.EpsLeadEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaEpsLeadRepository extends JpaRepository<EpsLeadEntity, Long> {

}
