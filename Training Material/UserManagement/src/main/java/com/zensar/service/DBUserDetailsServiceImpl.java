package com.zensar.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.zensar.entity.UserEntity;
import com.zensar.repo.UserRepository;

@Service
public class DBUserDetailsServiceImpl implements UserDetailsService {

	@Autowired
	UserRepository userRepository;
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		List<UserEntity> userEntityList = userRepository.findByUsername(username);
		if(userEntityList==null || userEntityList.size()==0) { //username not found
			throw new UsernameNotFoundException(username);
		}
		else { //username exist into database
			UserEntity userEntity = userEntityList.getFirst();
			String roles = userEntity.getRoles(); // ROLE_ADMIN, ROLE_USER
			Collection<GrantedAuthority> authorities = new ArrayList<>();
			for(String role: roles.split(",")) {
				authorities.add(new SimpleGrantedAuthority(role.trim()));
			}
			return new User(username, passwordEncoder.encode(userEntity.getPassword()), authorities);
		}
	}

}
