package br.gov.CE.Payroll.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.gov.CE.Payroll.dto.loginReplyDTO;
import br.gov.CE.Payroll.dto.loginRequestDTO;

import br.gov.CE.Payroll.repository.UserRepository;
import br.gov.CE.Payroll.security.jwtUtil;
import br.gov.CE.Payroll.model.user;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class authController {

    private final UserRepository userRepository;
    private final jwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public authController(UserRepository userRepository, jwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<loginReplyDTO> login(@RequestBody loginRequestDTO loginRequest) {
        Optional<user> userOptional = userRepository.findByUsername(loginRequest.getUsername());

        if (userOptional.isPresent()) {
            user user = userOptional.get();

            if (!user.isEnabled()) {
                return ResponseEntity.status(403).body(new loginReplyDTO(null));
            }

            if (passwordEncoder.matches(loginRequest.getPassword(), user.getPasswordHash())) {
                String token = jwtUtil.generateToken(user.getUsername());
                return ResponseEntity.ok(new loginReplyDTO(token));
            }
        }

        return ResponseEntity.status(401).body(new loginReplyDTO(null));
    }
}
