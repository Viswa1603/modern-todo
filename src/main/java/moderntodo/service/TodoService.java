package moderntodo.service;

import moderntodo.entity.Todo;
import moderntodo.respository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TodoService {
    private final TodoRepository todoRepository;
    public TodoService(TodoRepository todoRepository)
    {
        this.todoRepository=todoRepository;

    }
    public Todo saveTodo(Todo todo)
    {
        return todoRepository.save(todo);
    }
    public List<Todo> getallTodos()
    {
        return todoRepository.findAll();
    }
    public Todo getTodoByid(Long id)
    {
        return todoRepository.findById(id).orElseThrow(()->new RuntimeException("Todo notfound"));
    }
    public Todo getTodoBytitle(String name)
    {
        return todoRepository.findByTitle(name).orElseThrow();
    }
}