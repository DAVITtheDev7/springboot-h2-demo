package dav.project.demo_2_db

import org.springframework.data.repository.CrudRepository

interface MessageRepository : CrudRepository<Message, String>