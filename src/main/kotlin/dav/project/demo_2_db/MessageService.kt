package dav.project.demo_2_db

import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import java.util.*


@Service
class MessageService(
    private val db: MessageRepository
) {



    fun save(message: Message): Message = db.save(message)

    fun findMessages(): List<Message> = db.findAll().toList()

    fun findMessageById(id: String): Message? = db.findByIdOrNull(id)
}