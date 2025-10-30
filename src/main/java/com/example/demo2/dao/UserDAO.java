package com.example.demo2.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.example.demo2.dto.UserDTO;

//@Component(x)
//@Repository(x)

@Mapper
public interface UserDAO {

	List<UserDTO> getUserList();

	void setUserInput(@Param("dto") UserDTO dto);

	UserDTO getUserMidCheck(@Param("mid")String mid);

	int setUserDelete(@Param("idx")int idx);

	UserDTO getUserUpdate(@Param("dto")UserDTO dto);


}
