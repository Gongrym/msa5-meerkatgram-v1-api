package com.meerkatgram.v1.global.security.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

/*
* 'Application.yaml'의 'cors' 설정값 바인딩
* @param allowedOrigins 요청을 허용할 화면 주소 목록
* */
@ConfigurationProperties(prefix="cors")
public record CorsProperties(
    List<String> allowedOrigins
) {

    /*
    * CORS 설정
    *   - Cross Origin에서 브라우저와 서버가 통신을 할때, 브라우저에서 발생시키는 에러
    *   - 허용할 화면의 주소는 'Application.yaml'에 'cors.allowed-origins'에 설정 하고 있음.
    * */
    @Bean
    public CorsConfigurationSource corsConfigurationSource(CorsProperties corsProperties){
        CorsConfiguration configuration = new CorsConfiguration();
        // Cross Origin 요청을 허용할 도메인(Origin) 목록을 설정
        configuration.setAllowedOrigins(corsProperties.allowedOrigins());
        // 허용할 Http Method 목록 설정 ('OPTIONS'는 Preflight 요청을 위해 추가 필수)
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        // 허용할 Http Header 목록 설정
        configuration.setAllowedHeaders(List.of("*"));
        // Credential 정보(Cookie, Authorization 헤더 등등) 허용 설정
        configuration.setAllowCredentials(true);

        // URL 패턴별로 CORS 설정을 맵핑할 Source 객체 생성
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // 어플리케이션의 모든 경로에 대해 CORS정책을 적용
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
}
