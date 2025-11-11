package site.esgaida.api.usage.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import site.esgaida.api.common.domain.Messenger;
import site.esgaida.api.usage.domain.UsageDTO;

@Repository
public class UsageRepository {

    public Messenger save(UsageDTO usage) {
        return Messenger.builder()
                .code(200)
                .message("UsageData saved successfully")
                .build();
    }

    public Messenger saveAll(List<UsageDTO> usages) {
        return Messenger.builder()
                .code(200)
                .message("UsageData saved successfully")
                .build();
    }

    public Messenger update(UsageDTO usage) {
        return Messenger.builder()
                .code(200)
                .message("UsageData updated successfully")
                .build();
    }

    public Messenger delete(String corporate) {
        return Messenger.builder()
                .code(200)
                .message("UsageData deleted successfully")
                .build();
    }

    public Messenger findById(String corporate) {
        return Messenger.builder()
                .code(200)
                .message("UsageData found successfully")
                .build();
    }

    public Messenger findAll() {
        return Messenger.builder()
                .code(200)
                .message("UsageData found successfully")
                .build();
    }

}
