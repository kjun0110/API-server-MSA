package site.esgaida.api.soccer.search;

import org.springframework.stereotype.Component;

@Component
public class SearchFacade {

    public void search(String keyword) {
        System.out.println("[SearchFacade] 검색 키워드: " + keyword);
    }
}
