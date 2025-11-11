package site.esgaida.api.soccer.search;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import site.esgaida.api.common.domain.Messenger;

@RestController
@RequestMapping("/soccer/search")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class SearchController {

    private final SearchFacade searchFacade;

    @GetMapping
    public Messenger search(@RequestParam String keyword) {
        searchFacade.search(keyword);
        return Messenger.builder()
                .code(200)
                .message("검색 키워드가 Sysout 에 기록되었습니다.")
                .build();
    }
}
