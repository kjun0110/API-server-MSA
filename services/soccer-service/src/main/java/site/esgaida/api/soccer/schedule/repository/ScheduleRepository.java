package site.esgaida.api.soccer.schedule.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import site.esgaida.api.common.domain.Messenger;
import site.esgaida.api.soccer.schedule.domain.ScheduleDTO;

@Repository
public class ScheduleRepository {

    public Messenger save(ScheduleDTO schedule) {
        return Messenger.builder()
                .code(200)
                .message("ScheduleData saved successfully")
                .build();
    }

    public Messenger saveAll(List<ScheduleDTO> schedules) {
        return Messenger.builder()
                .code(200)
                .message("ScheduleData saved successfully")
                .build();
    }

    public Messenger update(ScheduleDTO schedule) {
        return Messenger.builder()
                .code(200)
                .message("ScheduleData updated successfully")
                .build();
    }

    public Messenger delete(String scheDate) {
        return Messenger.builder()
                .code(200)
                .message("ScheduleData deleted successfully")
                .build();
    }

    public Messenger findById(String scheDate) {
        return Messenger.builder()
                .code(200)
                .message("ScheduleData found successfully")
                .build();
    }

    public Messenger findAll() {
        return Messenger.builder()
                .code(200)
                .message("ScheduleData found successfully")
                .build();
    }

}
