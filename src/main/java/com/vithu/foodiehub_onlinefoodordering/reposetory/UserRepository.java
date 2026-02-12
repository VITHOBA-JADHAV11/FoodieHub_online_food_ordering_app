package com.vithu.foodiehub_onlinefoodordering.reposetory;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vithu.foodiehub_onlinefoodordering.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
