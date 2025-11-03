package com.process.sh4re.domain.auth.usecase;

import com.process.sh4re.global.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.process.sh4re.domain.auth.domain.User;

@Service
@RequiredArgsConstructor
public class CustomUserDetailUseCase implements UserDetailsService {

    private final UserUseCase userUseCase;

    @Override
    @Transactional(readOnly = true, transactionManager = "mainTransactionManager")
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userUseCase.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
        return new UserPrincipal(user);
    }

    // This method is used by JwtAuthenticationFilter
    @Transactional(readOnly = true, transactionManager = "mainTransactionManager")
    public UserDetails loadUserById(Long id) {
        User user = userUseCase.findById(id)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with id: " + id));

        return new UserPrincipal(user);
    }
}
