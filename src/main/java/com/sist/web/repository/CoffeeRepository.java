package com.sist.web.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sist.web.dto.CoffeeDTO;
import com.sist.web.entity.CoffeeEntity;
/*
 * 	private int id;
	
	private String category_name;
	private String menu_name;
	private String image_url;
	
	private int calories_kcal;
	private int caffeine_mg;
	private int sodium_mg;
	private int sugar_g;
	private int saturated_fat_g;
	private int protein_g;
 */
public interface CoffeeRepository extends JpaRepository<CoffeeEntity, Integer>{
	@Query(value = "SELECT id,menu_name as menu, image_url as image, category_name as category "
			+ "FROM paikdabang_menu "
			+ "WHERE category_name=:category "
			+ "OFFSET :start ROWS FETCH NEXT 6 ROWS ONLY",nativeQuery = true)
	public List<CoffeeDTO.list> cafeListData(@Param("category") String category, @Param("start") int start);
	
	@Query(value = "SELECT CEIL(COUNT(*)/6.0) FROM paikdabang_menu WHERE category_name=:category",nativeQuery = true)
	public int cafeListCount(@Param("category") String category);
	
	
}
