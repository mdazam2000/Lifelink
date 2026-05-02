package com.lifelink.blooddonation.Service;

import com.lifelink.blooddonation.Entity.User;
import com.lifelink.blooddonation.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    public List<User> getUsersByAdmin(Long adminId)
    {
        return userRepository.findAllByAdmin_AdminId(adminId);
    }

    public User insertuser(User user)
    {
        return userRepository.save(user);
    }

    public User updateuser(long uId, User user1)
    {
        User user2=userRepository.findById(uId).orElse(null);
        user2.setPassword(user1.getPassword());
        user2.setU_bloodgroup(user1.getU_bloodgroup());
        user2.setU_name(user1.getU_name());
        user2.setU_phoneno(user1.getU_phoneno());
        return userRepository.save(user2);
    }

    public User deleteuser(long uId)
    {
        User user3=userRepository.findById(uId).orElse(null);
        if (user3 != null)
        {
            userRepository.delete(user3);
        }
        return user3;
    }
}
