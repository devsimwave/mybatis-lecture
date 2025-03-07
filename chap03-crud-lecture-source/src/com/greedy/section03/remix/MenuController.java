package com.greedy.section03.remix;

import java.util.List;
import java.util.Map;

public class MenuController {
	
	private final PrintResult printResult;
	private final MenuService menuService;
	
	public MenuController() {
		printResult = new PrintResult();
		menuService = new MenuService();
	}

	public void selectAllMenu() {
		
		List<MenuDTO> menuList = menuService.selectAllMenu();
		
		if(menuList != null) {
			printResult.printMenuList(menuList);
		} else {
			printResult.printErrorMessage("selectList");
		}
	}

	public void selectMenuByCode(Map<String, String> parameter) {
		
	}

	public void registMenu(Map<String, String> parameter) {
		
	}

	public void modifyMenu(Map<String, String> parameter) {
		
	}

	public void deleteMenu(Map<String, String> parameter) {
		
	}

}
