package com.greedy.common;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class MenuDTO {
	
	private int code;
	private String name;
	private int price;
	private int categoryCode;
	private String orderableStatus;
	
}
