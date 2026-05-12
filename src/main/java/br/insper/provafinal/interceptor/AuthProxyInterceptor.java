package br.insper.provafinal.interceptor;

import br.insper.provafinal.model.Role;
import br.insper.provafinal.model.User;
import br.insper.provafinal.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Optional;

@Component
public class AuthProxyInterceptor implements HandlerInterceptor {

    @Autowired
    private UserRepository userRepository;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String method = request.getMethod();

        if ("GET".equalsIgnoreCase(method)) {
            return true;
        }

        String userIdHeader = request.getHeader("X-USER-ID");

        if (userIdHeader == null || userIdHeader.isEmpty()) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "acesso não foi liberado: Cabeçalho X-USER-ID ausente");
            return false;
        }

        try {
            Long userId = Long.parseLong(userIdHeader);
            Optional<User> userOpt = userRepository.findById(userId);

            if (userOpt.isPresent() && userOpt.get().getPapel() == Role.ADMIN) {
                return true;
            } else {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "acesso não foi liberado: Apenas ADMIN pode modificar dados.");
                return false;
            }
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID de usuário inválido no cabeçalho");
            return false;
        }
    }
}