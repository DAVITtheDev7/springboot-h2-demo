package dav.project.demo_2_db

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.net.URI

@RestController
@RequestMapping
class MessageController(
    private val service: MessageService
) {

    @GetMapping
    fun listMessages(): List<Message> = service.findMessages()

    @PostMapping
    fun post(@RequestBody message: Message): ResponseEntity<Message> {
        val savedMessage = service.save(message)
        val location = URI.create("/messages/${savedMessage.id}")
        return ResponseEntity.created(location).body(savedMessage)
    }
}
