package com.greedy.section03.remix;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import static com.greedy.section03.remix.Template.getSqlSession;

public class MenuService {

	public List<MenuDTO> selectAllMenu() {

		SqlSession sqlSession = getSqlSession();
		
		MenuMapper menuMapper = sqlSession.getMapper(MenuMapper.class);
		List<MenuDTO> menuList = menuMapper.selectAllMenu();
		
		sqlSession.close();
		
		return menuList;
	}
	
	
}
