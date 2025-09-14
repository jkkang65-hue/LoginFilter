package com.dao;

import com.vo.UserVO;

public class UserDAO {

	public static UserVO login(UserVO userVO) {
		
		System.out.println("Debug> userVO : " + userVO);
		
		if (userVO.getPassword().equals("jkkang123"))
			userVO.setValid(true);
		else
			userVO.setValid(false);
		
		return userVO;
	}
}