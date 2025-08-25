package Astravue.events.calendar;

import Astravue.events.calendar.models.Event;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("Api/event")
public class EventController {


    private final EventRepository repo;

    public EventController(EventRepository repo) {
        this.repo = repo;
    }

    // Create
    @PostMapping
    public Event create(@RequestBody Event event) {
    	System.out.print(event.getTitle());
        return repo.save(event);
    }

    // Read all (sorted)
    @GetMapping
    public List<Event> all() {
        return repo.findAllByOrderByStartDateTimeAsc();
    }


    @GetMapping("/{id}")
    public Event get(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Event update(@PathVariable Long id, @RequestBody Event event) {
        Event existing = repo.findById(id).orElseThrow();
        existing.setTitle(event.getTitle());
        existing.setDescription(event.getDescription());
        existing.setStartDateTime(event.getStartDateTime());
        existing.setEndDateTime(event.getEndDateTime());
        existing.setAllDay(event.isAllDay());
        return repo.save(existing);
    }

    // Delete
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}

