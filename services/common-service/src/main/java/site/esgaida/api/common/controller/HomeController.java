package site.esgaida.api.common.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import site.esgaida.api.common.domain.Messenger;

@RestController
@Tag(name = "Home", description = "홈 API")
public class HomeController {

    @Operation(summary = "API 서버 상태 확인", description = "API 서버가 정상적으로 실행 중인지 확인합니다.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "API 서버가 정상적으로 실행 중입니다.", content = @Content(schema = @Schema(implementation = Messenger.class)))
    })
    @GetMapping("/")
    public Messenger home() {
        return Messenger.builder()
                .code(200)
                .message("API Server is running. visit /docs for Swagger UI.")
                .build();
    }

    @GetMapping("/docs")
    public RedirectView docs() {
        return new RedirectView("/swagger-ui/index.html");
    }
}
