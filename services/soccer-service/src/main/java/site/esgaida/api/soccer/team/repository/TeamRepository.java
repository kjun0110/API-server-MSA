package site.esgaida.api.soccer.team.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import site.esgaida.api.common.domain.Messenger;
import site.esgaida.api.soccer.team.domain.TeamDTO;

@Repository
public class TeamRepository {

    public Messenger save(TeamDTO team) {
        return Messenger.builder()
                .code(200)
                .message("TeamData saved successfully")
                .build();
    }

    public Messenger saveAll(List<TeamDTO> teams) {
        return Messenger.builder()
                .code(200)
                .message("TeamData saved successfully")
                .build();
    }

    public Messenger update(TeamDTO team) {
        return Messenger.builder()
                .code(200)
                .message("TeamData updated successfully")
                .build();
    }

    public Messenger delete(String teamId) {
        return Messenger.builder()
                .code(200)
                .message("TeamData deleted successfully")
                .build();
    }

    public Messenger findById(String teamId) {
        return Messenger.builder()
                .code(200)
                .message("TeamData found successfully")
                .build();
    }

    public Messenger findAll() {
        return Messenger.builder()
                .code(200)
                .message("TeamData found successfully")
                .build();
    }

}
