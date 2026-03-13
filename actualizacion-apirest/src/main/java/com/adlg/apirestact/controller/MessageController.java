package com.adlg.apirestact.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adlg.apirestact.entity.Message;

@RestController
@RequestMapping("/api/messages")
public class MessageController
{
	private List<Message> messages = new ArrayList<>();
	
	public MessageController()
	{
		messages.add(new Message(1,"Mensaje 1"));
		messages.add(new Message(2,"Mensaje 2"));
	}
	
	@GetMapping
	public List<Message> listarMensajes()
	{
		return messages;
	}

	@GetMapping("/{id}")
	public Message getMessageId(@PathVariable int id)
	{
		Optional<Message> message = messages.stream()
				.filter(m -> m.getId() == id)
				.findFirst();
		return message.orElse(null);
	}
	
	@PostMapping
	public Message createMessage(@RequestBody Message message)
	{
		messages.add(message);
		return message;
	}
	
	@DeleteMapping("/{id}")
	public void deleteMessage(@PathVariable int id)
	{
		messages.removeIf(m -> m.getId() == id);
	}
}
