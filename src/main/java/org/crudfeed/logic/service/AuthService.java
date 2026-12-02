package org.crudfeed.logic.service;

import org.crudfeed.data.entity.User;
import org.crudfeed.data.repository.UserRepository;
import org.crudfeed.logic.util.PasswordUtil;
import org.crudfeed.protocol.dto.account.AuthResultResponseDto;
import org.crudfeed.protocol.dto.account.UserResponseDto;
import org.springframework.stereotype.Service;

import java.time.Instant;

import static org.crudfeed.protocol.model.Role.*;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public AuthResultResponseDto signUp(String email, String nickname, String displayName, String incomingHash) {
        if (nickname == null || nickname.isBlank() || displayName == null || displayName.isBlank()) {
            return new AuthResultResponseDto(false, "Nickname or display name cannot be empty!", null);
        }

        if (nickname.length() > 24) {
            return new AuthResultResponseDto(false, "Nickname too long! Max: 24 characters", null);
        }

        if (displayName.length() > 64) {
            return new AuthResultResponseDto(false, "Display name too long! Max: 64 characters", null);
        }

        if (userRepository.findByNickname(nickname) != null || userRepository.findByEmail(email) != null) {
            return new AuthResultResponseDto(false, "User with this email or nickname already exists!", null);
        }

        Instant now = Instant.now();
        String bcryptHash = PasswordUtil.hashPassword(incomingHash);

        User user = new User();
        user.setEmail(email);
        user.setNickname(nickname);
        user.setDisplayName(displayName);
        user.setPassword(bcryptHash);
        user.setBio("The nullable bio...");
        user.setRole(USER);
        user.setLastSeen(now);
        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        user.setBanned(false);
        user.setVerifiedEmail(false);
        user.setDeleted(false);

        User saved = userRepository.signUp(user);
        UserResponseDto dto = new UserResponseDto(
                saved.getId(), saved.getEmail(), saved.getNickname(), saved.getDisplayName(), saved.getRole()
        );
        return new AuthResultResponseDto(true, null, dto);
    }

    public AuthResultResponseDto signIn(String email, String incomingHash) {
        User user = userRepository.findByEmail(email);

        if (user == null) {
            return new AuthResultResponseDto(false, "User not found!", null);
        }
        if (user.isDeleted()) {
            return new AuthResultResponseDto(false, "User is deleted!", null);
        }
        if (user.isBanned()) {
            return new AuthResultResponseDto(false, "User is banned!", null);
        }
        if (!PasswordUtil.checkPassword(incomingHash, user.getPassword())) {
            return new AuthResultResponseDto(false, "Invalid password!", null);
        }

        userRepository.updateLastSeen(user.getId(), Instant.now());
        UserResponseDto dto = new UserResponseDto(
                user.getId(), user.getEmail(), user.getNickname(), user.getDisplayName(), user.getRole()
        );
        return new AuthResultResponseDto(true, null, dto);
    }
}