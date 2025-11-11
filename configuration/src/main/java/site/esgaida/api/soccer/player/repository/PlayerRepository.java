package site.esgaida.api.soccer.player.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import site.esgaida.api.common.domain.Messenger;
import site.esgaida.api.soccer.player.domain.PlayerDTO;

@Repository
public class PlayerRepository {

    public Messenger save(PlayerDTO player) {
        return Messenger.builder()
                .code(200)
                .message("PlayerData saved successfully")
                .build();
    }

    public Messenger saveAll(List<PlayerDTO> players) {
        return Messenger.builder()
                .code(200)
                .message("PlayerData saved successfully")
                .build();
    }

    public Messenger update(PlayerDTO player) {
        return Messenger.builder()
                .code(200)
                .message("PlayerData updated successfully")
                .build();
    }

    public Messenger delete(String playerId) {
        return Messenger.builder()
                .code(200)
                .message("PlayerData deleted successfully")
                .build();
    }

    public Messenger findById(String playerId) {
        return Messenger.builder()
                .code(200)
                .message("PlayerData found successfully")
                .build();
    }

    public Messenger findAll() {
        return Messenger.builder()
                .code(200)
                .message("PlayerData found successfully")
                .build();
    }

}
