package com.example.Repository;

import com.example.Entity.Consellor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsellorRepo extends JpaRepository<Consellor, Integer> {

    public Consellor findByEmailAndPwd(String email, String pwd);
    public Consellor findByEmail(String email);

}
