package moderntodo.controller;
import moderntodo.entity.Todo;
import moderntodo.respository.TodoRepository;
import moderntodo.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {
    private final TodoService todoService;

     public TodoController(TodoService todoService)
     {
         this.todoService = todoService;
     }
     @PostMapping
    public Todo createTodo(@RequestBody Todo todo)
     {
         return todoService.saveTodo(todo);
     }
     @GetMapping
    public List<Todo> getAllTodos()
     {
         return todoService.getallTodos();
     }
     @GetMapping("/{id}")
    public Todo getTodoById(@PathVariable Long id)
     {
         return todoService.getTodoByid(id);
     }
     @GetMapping("title/{name}")

     public Todo getTodoByTitle (@PathVariable String name)
     {
        return todoService.getTodoBytitle(name);
     }
}
