package com.greedy.section01.xml;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.greedy.common.MenuDTO;
import com.greedy.common.SearchCriteria;

public class MenuController {
	
	private final MenuService menuService;
	
	public MenuController() {
		menuService = new MenuService();
	}

	public void selectMenuByPrice(Map<String, String> parameter) {
		
		int price = Integer.parseInt(parameter.get("price"));
		
		/* 동적 sql의 조건문에서는 기본자료형 값을 이용할 수 없다.
		 * hashmap의 key 혹은 dto의 getter를 이용하여 값을 확인한다.
		 * */
		Map<String, Integer> map = new HashMap<>();
		map.put("price", price);
		
		List<MenuDTO> menuList = menuService.selectMenuByPrice(map);
		
		if(menuList != null) {
			if(menuList.size() == 0) {
				System.out.println("조회 결과가 없습니다.");
			} else {
				for(MenuDTO menu : menuList) {
					System.out.println(menu);
				}
			}
		} else {
			System.out.println("검색 실패!");
		}
	}

	public void searchMenu(Map<String, String> parameter) {
		
		String condition = parameter.get("condition");
		String value = parameter.get("value");
		
		SearchCriteria searchCriteria = new SearchCriteria(condition, value);
		
		List<MenuDTO> menuList = menuService.searchMenu(searchCriteria);
		
		if(menuList != null) {
			if(menuList.size() == 0) {
				System.out.println("검색 결과가 존재하지 않습니다.");
			} else {
				for(MenuDTO menu : menuList) {
					System.out.println(menu);
				}
			}
		} else {
			System.out.println("검색 실패!");
		}
		
	}

	public void searchMenuBySubCategory(Map<String, String> parameter) {
		
		String value = parameter.get("value");
		
		SearchCriteria searchCriteria = new SearchCriteria();
		searchCriteria.setValue(value);
		
		List<MenuDTO> menuList = menuService.searchMenuBySupCategory(searchCriteria);
		
		if(menuList != null) {
			if(menuList.size() > 0) {
				for(MenuDTO menu : menuList) {
					System.out.println(menu);
				}
			} else {
				System.out.println("검색결과가 존재하지 않습니다.");
			}
		} else {
			System.out.println("검색에 실패하셨습니다.");
		}
		
		
	}

	public void searchMenuByRandomMenuCode(List<Integer> randomCode) {
		
		System.out.println(randomCode);
		
		List<MenuDTO> menuList = menuService.searchMenuByRandomCode(randomCode);
		
		if(menuList != null) {
			if(menuList.size() > 0) {
				for(MenuDTO menu : menuList) {
					System.out.println(menu);
				}
			} else {
				System.out.println("검색 결과가 존재하지 않습니다.");
			}
		} else {
			System.out.println("메뉴 조회 실패!!");
		}
		
	}

	public void searchMenuByCodeOrSearchAll(Map<String, String> parameter) {
		
		SearchCriteria searchCriteria = new SearchCriteria();
		searchCriteria.setCondition(parameter.get("condition"));
		searchCriteria.setValue(parameter.get("value"));
		
		List<MenuDTO> menuList = menuService.searchMenuByCodeOrSearchAll(searchCriteria);
		if(menuList != null) {
			if(menuList.size() > 0) {
				for(MenuDTO menu : menuList) {
					System.out.println(menu);
				}
			} else {
				System.out.println("검색 결과가 없습니다.");
			}
		} else {
			System.out.println("검색에 실패하셨습니다.");
		}
		
	}

	public void searchMenuByNameOrCategory(Map<String, String> parameter) {
		
		String categoryValue = parameter.get("categoryValue");
		String nameValue = parameter.get("nameValue");
		
		Map<String, Object> criteria = new HashMap<>();
		if(categoryValue != null) {
			criteria.put("categoryValue", Integer.parseInt(categoryValue));
		} else {
			criteria.put("categoryValue", null);
		}
		
		criteria.put("nameValue", nameValue);
		
		System.out.println("criteria : " + criteria);
		
		List<MenuDTO> menuList = menuService.searchMenuByNameOrCategory(criteria);
		
		if(menuList != null) {
			if(menuList.size() > 0) {
				for(MenuDTO menu : menuList) {
					System.out.println(menu);
				}
			} else {
				System.out.println("검색 결과가 없습니다.");
			}
		} else {
			System.out.println("검색에 실패하셨습니다.");
		}
		
	}

	public void modifyMenu(Map<String, String> parameter) {
		
		MenuDTO menu = new MenuDTO(); 
		menu.setCode(Integer.parseInt(parameter.get("code")));
		menu.setName(parameter.get("name"));
		menu.setPrice(Integer.parseInt(parameter.get("price")));
		menu.setCategoryCode(Integer.parseInt(parameter.get("categoryCode")));
		menu.setOrderableStatus(parameter.get("orderableStatus"));
		
		int result = menuService.modifyMenu(menu);
		
		if(result > 0) {
			System.out.println("메뉴 정보 변경에 성공하셨습니다.");
		} else {
			System.out.println("메뉴 정보 변경에 실패하셨습니다.");
		}
		
	}



}










