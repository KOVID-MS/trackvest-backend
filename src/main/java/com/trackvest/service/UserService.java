package com.trackvest.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.trackvest.dao.RoleDao;
import com.trackvest.dao.UserDao;
import com.trackvest.dao.entity.RoleEntity;
import com.trackvest.dao.entity.UserEntity;
import com.trackvest.dto.InvestmentOptionDTO;
import com.trackvest.dto.InvestorAssetsDTO;
import com.trackvest.dto.InvestorDTO;
import com.trackvest.dto.RoleDTO;
import com.trackvest.dto.TransactionDTO;
import com.trackvest.dto.UserDTO;
import com.trackvest.dto.UserRegistrationDTO;
import com.trackvest.dto.UserResponseDTO;
import com.trackvest.dto.UserRoleDTO;

@Service
public class UserService {

    @Autowired
    private UserDao userRepository;

    @Autowired
    private RoleDao roleRepository;

    @Autowired
    private UserRoleService userRoleService;

    @Autowired
    private InvestorService investorService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    // ===== Register User (with Investor) =====
    public UserResponseDTO registerUser(UserRegistrationDTO registrationDTO) {
        UserDTO userDTO = registrationDTO.getUser();
        InvestorDTO investorDTO = registrationDTO.getInvestor();

        if (userRepository.findByUsername(userDTO.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        // Create UserEntity
        UserEntity user = new UserEntity();
        BeanUtils.copyProperties(userDTO, user);
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        userRepository.save(user);

        // Assign INVESTOR role
        RoleEntity investorRole = roleRepository.findByRoleName("INVESTOR");
        if (investorRole == null) {
            throw new RuntimeException("INVESTOR role not found in database");
        }

        UserRoleDTO userRoleDTO = new UserRoleDTO();
        userRoleDTO.setUser(new UserDTO(user.getUserId(), user.getUsername(), null, null));

        RoleDTO roleDTO = new RoleDTO();
        BeanUtils.copyProperties(investorRole, roleDTO);
        userRoleDTO.setRole(roleDTO);

        userRoleService.assignRole(userRoleDTO);

        // Create InvestorEntity
        investorDTO.setUser(new UserDTO(user.getUserId(), user.getUsername(), null, null));
        if (investorDTO.getWalletBalance() == null) {
            investorDTO.setWalletBalance(java.math.BigDecimal.ZERO);
        }
        investorService.createInvestor(investorDTO);

        return mapToResponseDTO(user);
    }

    // ===== Login User =====
    public UserResponseDTO loginUser(UserDTO userDTO) {
        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    userDTO.getUsername(),
                    userDTO.getPassword()
                )
            );
        } catch (AuthenticationException e) {
            throw new RuntimeException("Invalid username or password");
        }

        UserEntity user = userRepository.findByUsername(userDTO.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return mapToResponseDTO(user);
    }

    // ===== Other methods returning UserDTO =====
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public UserDTO getUserById(Integer id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDTO(user);
    }

    public UserDTO updateUser(Integer id, UserDTO userDTO) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setUsername(userDTO.getUsername());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        userRepository.save(user);

        return mapToDTO(user);
    }

    public void deleteUser(Integer id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.delete(user);
    }

    // ===== Mapping Methods =====
    private UserResponseDTO mapToResponseDTO(UserEntity user) {
        UserResponseDTO response = new UserResponseDTO();

        // Copy basic user properties
        BeanUtils.copyProperties(user, response);

        // ===== Map Roles =====
        List<UserRoleDTO> roles = new ArrayList<>();
        if (user.getUserRoles() != null) {
            roles = user.getUserRoles().stream().map(ur -> {
                UserRoleDTO urDto = new UserRoleDTO();

                RoleDTO rDto = new RoleDTO();
                if (ur.getRole() != null) {
                    BeanUtils.copyProperties(ur.getRole(), rDto);
                }

                UserDTO uDto = new UserDTO();
                BeanUtils.copyProperties(user, uDto);
                uDto.setPassword(null); // avoid password exposure

                urDto.setUserRoleId(ur.getUserRoleId());
//                urDto.setUser(uDto);
                urDto.setRole(rDto);

                return urDto;
            }).collect(Collectors.toList());
        }
        response.setRoles(roles);

        // ===== Map Investor =====
        if (user.getInvestor() != null) {
            InvestorDTO investorDTO = new InvestorDTO();
            BeanUtils.copyProperties(user.getInvestor(), investorDTO);

            UserDTO investorUserDTO = new UserDTO();
            BeanUtils.copyProperties(user, investorUserDTO);
            investorUserDTO.setPassword(null);
//            investorDTO.setUser(investorUserDTO);

            // ===== Map Transactions =====
            if (user.getInvestor().getTransactions() != null) {
                investorDTO.setTransactions(
                    user.getInvestor().getTransactions().stream().map(t -> {
                        TransactionDTO tDto = new TransactionDTO();
                        BeanUtils.copyProperties(t, tDto);

                        // Map nested investor
//                        if (t.getInvestor() != null) {
//                            InvestorDTO invDto = new InvestorDTO();
//                            BeanUtils.copyProperties(t.getInvestor(), invDto);
//                            tDto.setInvestor(invDto);
//                        }

                        // Map nested investment
                        if (t.getInvestment() != null) {
                        	InvestmentOptionDTO invstDto = new InvestmentOptionDTO();
                            BeanUtils.copyProperties(t.getInvestment(), invstDto);
                            tDto.setInvestment(invstDto);
                        }

                        // Map transaction type enum to string
                        tDto.setTransactionType(t.getTransactionType() != null ? t.getTransactionType().name() : null);

                        return tDto;
                    }).collect(Collectors.toList())
                );
            }

            // ===== Map Assets =====
            if (user.getInvestor().getAssets() != null) {
                investorDTO.setAssets(
                    user.getInvestor().getAssets().stream().map(a -> {
                        InvestorAssetsDTO aDto = new InvestorAssetsDTO();
                        BeanUtils.copyProperties(a, aDto);

                        // Map nested investor
//                        if (a.getInvestor() != null) {
//                            InvestorDTO invDto = new InvestorDTO();
//                            BeanUtils.copyProperties(a.getInvestor(), invDto);
//                            aDto.setInvestor(invDto);
//                        }

                        // Map nested investment
                        if (a.getInvestment() != null) {
                            InvestmentOptionDTO invstDto = new InvestmentOptionDTO();
                            BeanUtils.copyProperties(a.getInvestment(), invstDto);
                            aDto.setInvestment(invstDto);
                        }

                        return aDto;
                    }).collect(Collectors.toList())
                );
            }

            response.setInvestor(investorDTO);
        }

        // ===== JWT Token =====
        response.setToken(jwtService.generateToken(user.getUsername()));

        return response;
    }


    private UserDTO mapToDTO(UserEntity user) {
        UserDTO dto = new UserDTO();
        BeanUtils.copyProperties(user, dto);
        return dto;
    }
}
