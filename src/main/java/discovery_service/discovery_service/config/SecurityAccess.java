package discovery_service.discovery_service.config;

import java.io.IOException;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class SecurityAccess extends OncePerRequestFilter {

    @Override
    public void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String header = request.getHeader("gateway-Request-discovery");

        if (!"true".equals(header)) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("there is a problem here");
        }

        filterChain.doFilter(request, response);
    }

}
