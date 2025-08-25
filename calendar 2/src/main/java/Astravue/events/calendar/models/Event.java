package Astravue.events.calendar.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Data
public class Event {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
//private Long id;
//    private String title;
//    private String description;
////    private LocalDateTime startDateTime;
////    private LocalDateTime endDateTime;
//    private boolean allDay;
//    private LocalDateTime createdAt = LocalDateTime.now();
//    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
//    private LocalDateTime startDateTime;
//
//    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
//    private LocalDateTime endDateTime;

private Long id;
@Column(name="title")
private String title;
@Column(name="description")
private String description;

@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
@Column(name = "start_date_time")
private LocalDateTime startDateTime;

@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
@Column(name="end_date_time")
private LocalDateTime endDateTime;

@Column(name="all_day")
private boolean allDay;

private LocalDateTime createdAt = LocalDateTime.now();

    
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public LocalDateTime getStartDateTime() {
		return startDateTime;
	}
	public void setStartDateTime(LocalDateTime startDateTime) {
		this.startDateTime = startDateTime;
	}
	public LocalDateTime getEndDateTime() {
		return endDateTime;
	}
	public void setEndDateTime(LocalDateTime endDateTime) {
		this.endDateTime = endDateTime;
	}
	public boolean isAllDay() {
		return allDay;
	}
	public void setAllDay(boolean allDay) {
		this.allDay = allDay;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
    
    


}
