package Astravue.events.calendar;

import Astravue.events.calendar.models.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
//crud operation
public interface EventRepository extends JpaRepository<Event,Long> {
    List<Event>findAllByOrderByStartDateTimeAsc();

}
