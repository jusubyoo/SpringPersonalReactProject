package com.sist.web.controller;

import java.util.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sist.web.dto.CoffeeDTO;
import com.sist.web.service.CoffeeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CoffeeRestController {
	private final CoffeeService cService;
	
	@GetMapping("/cafe/list")
	public ResponseEntity<Map> cafe_list_data(@RequestParam(name = "page", defaultValue = "1") int page)
	{
		Map result=new HashMap<>();
		List<Map> categories=new ArrayList<>();
		try
		{
			String[] catArr= {"음료","아이스크림/디저트","커피","빽스치노"};
			
			for (String category:catArr)
			{
				List<CoffeeDTO.list> list=cService.cafeListData(category, (page-1)*6);
				
				Map categoryMap=new HashMap<>();
				categoryMap.put("categoryName", category);
				categoryMap.put("list", list);
				
				categories.add(categoryMap);
			}
			result.put("categories", categories);
		}catch(Exception ex)
		{
			ex.printStackTrace();
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<>(result,HttpStatus.OK);
	}
}
