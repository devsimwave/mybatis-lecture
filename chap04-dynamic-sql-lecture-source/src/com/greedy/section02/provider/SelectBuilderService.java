package com.greedy.section02.provider;

import static com.greedy.common.Template.getSqlSession;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.greedy.common.MenuDTO;
import com.greedy.common.SearchCriteria;

public class SelectBuilderService {

	public void testSimpleStatement() {
		
		SqlSession sqlSession = getSqlSession();
		
		SelectBuilderMapper mapper = sqlSession.getMapper(SelectBuilderMapper.class);
		
		List<MenuDTO> menuList = mapper.selectAllMenu();
		
		if(menuList != null) {
			if(menuList.size() > 0) {
				for(MenuDTO menu : menuList) {
					System.out.println(menu);
				}
			} else {
				System.out.println("조회 결과가 존재하지 않습니다.");
			}
		} else {
			System.out.println("전체 메뉴 조회 실패!");
		}
		
		sqlSession.close();
		
	}

	public void testDynamicStatement(SearchCriteria searchCriteria) {
		
		SqlSession sqlSession = getSqlSession();
		SelectBuilderMapper mapper = sqlSession.getMapper(SelectBuilderMapper.class);
		
		List<MenuDTO> menuList = mapper.searchMenuByCondition(searchCriteria);
		
		if(menuList != null) {
			if(menuList.size() > 0) {
				for(MenuDTO menu : menuList) {
					System.out.println(menu);
				}
			} else {
				System.out.println("검색 결과가 존재하지 않습니다.");
			}
		} else {
			System.out.println("검색에 실패하셨습니다.");
		}
		
	}

}









