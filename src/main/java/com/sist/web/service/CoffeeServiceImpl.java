package com.sist.web.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sist.web.dto.CoffeeDTO;
import com.sist.web.repository.CoffeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CoffeeServiceImpl implements CoffeeService {
	private final CoffeeRepository cRepo;

	@Override
	public List<CoffeeDTO.list> cafeListData(String category, int start) {
		// TODO Auto-generated method stub
		return cRepo.cafeListData(category, start);
	}

	@Override
	public int cafeListCount(String category) {
		// TODO Auto-generated method stub
		return cRepo.cafeListCount(category);
	}
}
