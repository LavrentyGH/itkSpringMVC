package org.example.itkspringmvc.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.Ordered;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

//@Component
//@RequiredArgsConstructor
//@Order(10)
public class JwtAuthenticationFilter extends OncePerRequestFilter implements Ordered {

    private final JWTUtils jwtUtils;

    private final OurUserDetailedService ourUserDetailedService;

    public JwtAuthenticationFilter(JWTUtils jwtUtils, OurUserDetailedService ourUserDetailedService) {
        this.jwtUtils = jwtUtils;
        this.ourUserDetailedService = ourUserDetailedService;
    }

    @Override
    public int getOrder(){
        return Ordered.HIGHEST_PRECEDENCE + 10;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        // Шаг 1: Извлечение заголовка авторизации
        final String authorizationHeader = request.getHeader("Authorization");
        final String jwt;
        final String userName;

        // Шаг 2: Проверка наличия заголовка авторизации
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        // Шаг 3: Извлечение токена из заголовка
        jwt = authorizationHeader.substring(7);

        // Шаг 4: Извлечение имени пользователя из JWT токена
        userName = jwtUtils.extractUsername(jwt);

        // Шаг 5: Проверка валидности токена и аутентификации
        if (userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = ourUserDetailedService.loadUserByUsername(userName);
            if (jwtUtils.isTokenValid(jwt, userDetails)) {
                // Шаг 6: Создание нового контекста безопасности
                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );
                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            }
            // Шаг 7: Передача запроса на дальнейшую обработку в фильтр
            filterChain.doFilter(request, response);
        }
    }
}
