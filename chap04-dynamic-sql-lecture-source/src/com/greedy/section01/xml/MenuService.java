package com.greedy.section01.xml;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import static com.greedy.common.Template.getSqlSession;

import com.greedy.common.MenuDTO;
import com.greedy.common.SearchCriteria;

public class MenuService {

	public List<MenuDTO> selectMenuByPrice(Map<String, Integer> map) {
		
		SqlSession sqlSession = getSqlSession();
		
		DynamicSqlMapper mapper = sqlSession.getMapper(DynamicSqlMapper.class);
		
		List<MenuDTO> menuList = mapper.selectMenuByPrice(map);
		
		sqlSession.close();
		
		return menuList;
	}

	public List<MenuDTO> searchMenu(SearchCriteria searchCriteria) {
		
		SqlSession sqlSession = getSqlSession();
		
		DynamicSqlMapper mapper = sqlSession.getMapper(DynamicSqlMapper.class);
		
		List<MenuDTO> menuList = mapper.searchMenu(searchCriteria);
		
		sqlSession.close();
		
		return menuList;
	}


	public List<MenuDTO> searchMenuBySupCategory(SearchCriteria searchCriteria) {
		
		SqlSession sqlSession = getSqlSession();
		
		DynamicSqlMapper mapper = sqlSession.getMapper(DynamicSqlMapper.class);
		
		List<MenuDTO> menuList = mapper.searchMenuBySupCategory(searchCriteria);
		
		sqlSession.close();
		
		return menuList;
	}

	public List<MenuDTO> searchMenuByRandomCode(List<Integer> randomCode) {
		
		SqlSession sqlSession = getSqlSession();
		
		DynamicSqlMapper mapper = sqlSession.getMapper(DynamicSqlMapper.class);
		
		Map<String, List<Integer>> criteria = new HashMap<>();
		criteria.put("randomMenuCodeList", randomCode);
		List<MenuDTO> menuList = mapper.searchMenuByRandomMenuCode(criteria);
		
		sqlSession.close();
		
		return menuList;
	}

	public List<MenuDTO> searchMenuByCodeOrSearchAll(SearchCriteria searchCriteria) {
		
		SqlSession sqlSession = getSqlSession();
		
		DynamicSqlMapper mapper = sqlSession.getMapper(DynamicSqlMapper.class);
		
		List<MenuDTO> menuList = mapper.searchMenuByCodeOrSearchAll(searchCriteria);
		
		sqlSession.close();
		
		return menuList;
	}

	public List<MenuDTO> searchMenuByNameOrCategory(Map<String, Object> criteria) {
		
		SqlSession sqlSession = getSqlSession();
		
		DynamicSqlMapper mapper = sqlSession.getMapper(DynamicSqlMapper.class);
		
		List<MenuDTO> menuList = mapper.searchMenuByNameOrCategory(criteria);
		
		sqlSession.close();
		
		return menuList;
	}

	public int modifyMenu(MenuDTO menu) {
		
		SqlSession sqlSession = getSqlSession();
		
		DynamicSqlMapper mapper = sqlSession.getMapper(DynamicSqlMapper.class);
		
		int result = mapper.modifyMenu(menu);
		
		if(result > 0) {
			sqlSession.commit();
		} else {
			sqlSession.rollback();
		}
		
		sqlSession.close();
		
		return result;
	}





}
