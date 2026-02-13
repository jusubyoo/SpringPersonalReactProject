package com.sist.web.service;

import java.util.List;

import com.sist.web.dto.CoffeeDTO;

public interface CoffeeService {
	public List<CoffeeDTO.list> cafeListData( String category, int start);
	public int cafeListCount(String category);
}
