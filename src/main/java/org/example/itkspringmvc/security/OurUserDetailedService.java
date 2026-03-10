package org.example.itkspringmvc.security;

import lombok.RequiredArgsConstructor;
import org.example.itkspringmvc.model.UserEntity;
import org.example.itkspringmvc.repository.UserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OurUserDetailedService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
        UserEntity userEntity = userRepository.findByUserName(userName)
                .orElseThrow(() -> new UsernameNotFoundException(userName));
        return User.builder()
                .username(userEntity.getName())
                .password(userEntity.getPassword())
                .roles(userEntity.getRole().name())
                .build();
    }
}
