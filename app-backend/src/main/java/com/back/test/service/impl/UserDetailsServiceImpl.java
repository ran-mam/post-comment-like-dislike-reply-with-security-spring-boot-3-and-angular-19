// package com.back.test.service.impl;

// import java.util.Optional;

// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.security.core.userdetails.UserDetailsService;
// import org.springframework.security.core.userdetails.UsernameNotFoundException;
// import org.springframework.stereotype.Service;

// import com.back.test.entities.User;
// import com.back.test.repository.UserRepo;

// import lombok.RequiredArgsConstructor;

// @Service
// @RequiredArgsConstructor
// public class UserDetailsServiceImpl implements UserDetailsService {

//     private final UserRepo userRepo;

//     @Override
//     public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
//         Optional<User> user = userRepo.findByEmail(email);
//         if (user.isEmpty())
//             throw new UsernameNotFoundException("User not found: " + email);

// 		return user.get();
//     }

// }
