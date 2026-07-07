package com.example.stubApplication.Repository;

import com.example.stubApplication.Entity.MessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<MessageEntity, Long>
{

}
