import java.time.LocalTime;
import java.time.LocalDate;
public class Task {
    private String name;
    private LocalDate date;
    private LocalTime time;
    private boolean completed;

    public Task (String name, LocalDate date, LocalTime time) {
        this.name = name;
        this.time = time;
        this.date = date;
        this.completed = false;
    }

    public void markComplete() {
        completed = true;
    }

    public String getTaskInfo() {
        String status;
        String taskinfo;
        if (completed){
            status = "[X]";
        }
        else{
            status = "[ ]";
        }
        taskinfo = String.format("%s %s - %s %s", status, name, date, time);
        return taskinfo;
    }

    public String getName() {
        return name;
    }
    
    public LocalDate getDate() {
        return date;
    }
    
    public LocalTime getTime() {
        return time;
    }
    
    public boolean isCompleted() {
        return completed;
    }
}