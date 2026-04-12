package com.lab6.dangvansang_lab6_java6;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

@Service
public class JwtAuthFilter extends OncePerRequestFilter {

	@Autowired
	JwtService jwtService;

	@Autowired
	UserDetailsService userService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		if (SecurityContextHolder.getContext().getAuthentication() == null) {
			var authorization = request.getHeader("Authorization");
			if (authorization != null && authorization.startsWith("Bearer ")) {
				var token = authorization.substring(7).trim();
				try {
					var claims = jwtService.getBody(token);
					if (jwtService.validate(claims)) {
						var username = claims.getSubject();
						UserDetails user = userService.loadUserByUsername(username);
						var auth = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
						SecurityContextHolder.getContext().setAuthentication(auth);
					}
				} catch (JwtException | IllegalArgumentException ignored) {
				}
			}
		}
		filterChain.doFilter(request, response);
	}
}
