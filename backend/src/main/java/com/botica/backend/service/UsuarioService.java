package com.botica.backend.service;

import com.botica.backend.model.LoginRequest;
import com.botica.backend.model.LoginResponse;
import com.botica.backend.model.Usuario;
import com.botica.backend.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    public LoginResponse autenticar(LoginRequest loginRequest) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(loginRequest.getEmail());
        
        if (usuarioOpt.isEmpty()) {
            return new LoginResponse(false, "Usuario no encontrado", null, null);
        }
        
        Usuario usuario = usuarioOpt.get();
        
        if (passwordEncoder.matches(loginRequest.getPassword(), usuario.getPassword())) {
            return new LoginResponse(true, "Login exitoso", usuario.getNombre(), usuario.getRol().toString());
        } else {
            return new LoginResponse(false, "Contraseña incorrecta", null, null);
        }
    }

}