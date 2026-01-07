package com.javaexpress.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.javaexpress.dto.CredentialDto;
import com.javaexpress.dto.UserDto;
import com.javaexpress.helper.UserMappingHelper;
import com.javaexpress.model.Credential;
import com.javaexpress.model.User;
import com.javaexpress.repository.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    // ================= SAVE =================
    @Override
    public UserDto save(UserDto userDto) {

        User user = UserMappingHelper.map(userDto);

        log.info("Saving user with email: {}", user.getEmail());

        User savedUser = userRepository.save(user);
        return UserMappingHelper.map(savedUser);
    }

    // ================= FIND BY ID =================
    @Override
    public UserDto findById(Integer userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found in DB"));

        return UserMappingHelper.map(user);
    }

    // ================= FIND ALL =================
    @Override
    public List<UserDto> findAll() {

        return userRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(User::getUserId))
                .map(UserMappingHelper::map)
                .collect(Collectors.toList());
    }

    // ================= UPDATE =================
    @Override
    public UserDto update(Integer userId, UserDto userDto) {

        // 1️⃣ Fetch existing user
        User dbUser = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2️⃣ Copy simple fields (VERY IMPORTANT EXCLUSIONS)
        BeanUtils.copyProperties(
                userDto,
                dbUser,
                "userId",
                "credential",
                "address"
        );

        // 3️⃣ Update credential if provided
        if (userDto.getCredentialDto() != null) {

            if (dbUser.getCredential() == null) {
                Credential credential = new Credential();
                credential.setUser(dbUser); // 🔥 REQUIRED for mapping
                dbUser.setCredential(credential);
            }

            Credential dbCred = dbUser.getCredential();
            CredentialDto dtoCred = userDto.getCredentialDto();

            if (dtoCred.getUsername() != null)
                dbCred.setUsername(dtoCred.getUsername());

            if (dtoCred.getPassword() != null)
                dbCred.setPassword(dtoCred.getPassword());

            if (dtoCred.getRoleBasedAuthority() != null)
                dbCred.setRoleBasedAuthority(dtoCred.getRoleBasedAuthority());

            if (dtoCred.getIsEnabled() != null)
                dbCred.setIsEnabled(dtoCred.getIsEnabled());

            if (dtoCred.getIsAccountNonExpired() != null)
                dbCred.setIsAccountNonExpired(dtoCred.getIsAccountNonExpired());

            if (dtoCred.getIsAccountNonLocked() != null)
                dbCred.setIsAccountNonLocked(dtoCred.getIsAccountNonLocked());

            if (dtoCred.getIsCredentialNonExpired() != null)
                dbCred.setIsCredentialNonExpired(dtoCred.getIsCredentialNonExpired());
        }

        // 4️⃣ Save and return updated user
        User updatedUser = userRepository.save(dbUser);
        return UserMappingHelper.map(updatedUser);
    }

    // ================= DELETE =================
    @Override
    public void deleteById(Integer userId) {
        userRepository.deleteById(userId);
    }

    // ================= FIND BY USERNAME =================
    @Override
    public UserDto findByUsername(String username) {

        User user = userRepository.findByCredentialUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return UserMappingHelper.map(user);
    }
}
