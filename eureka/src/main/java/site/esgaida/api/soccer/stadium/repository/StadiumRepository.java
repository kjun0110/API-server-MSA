package site.esgaida.api.soccer.stadium.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import site.esgaida.api.common.domain.Messenger;
import site.esgaida.api.soccer.stadium.domain.StadiumDTO;

@Repository
public class StadiumRepository {

    public Messenger save(StadiumDTO stadium) {
        return Messenger.builder()
                .code(200)
                .message("StadiumData saved successfully")
                .build();
    }

    public Messenger saveAll(List<StadiumDTO> stadiums) {
        return Messenger.builder()
                .code(200)
                .message("StadiumData saved successfully")
                .build();
    }

    public Messenger update(StadiumDTO stadium) {
        return Messenger.builder()
                .code(200)
                .message("StadiumData updated successfully")
                .build();
    }

    public Messenger delete(String stadiumId) {
        return Messenger.builder()
                .code(200)
                .message("StadiumData deleted successfully")
                .build();
    }

    public Messenger findById(String stadiumId) {
        return Messenger.builder()
                .code(200)
                .message("StadiumData found successfully")
                .build();
    }

    public Messenger findAll() {
        return Messenger.builder()
                .code(200)
                .message("StadiumData found successfully")
                .build();
    }

}
