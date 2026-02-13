package com.sist.web.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
/*
 *  ID              NOT NULL NUMBER         
	CATEGORY_NAME   NOT NULL VARCHAR2(100)  
	MENU_NAME       NOT NULL VARCHAR2(255)  
	IMAGE_URL                VARCHAR2(2048) 
	CALORIES_KCAL            NUMBER         
	CAFFEINE_MG              NUMBER         
	SODIUM_MG                NUMBER         
	SUGAR_G                  NUMBER         
	SATURATED_FAT_G          NUMBER         
	PROTEIN_G                NUMBER  
 */
@Entity
@Data
@Table(name = "paikdabang_menu")
public class CoffeeEntity {
	@Id
	private int id;
	
	private String category_name;
	private String menu_name;
	private String image_url;
	
	private int calories_kcal;
	private int caffeine_mg;
	private int sodium_mg;
	private int sugar_g;
	private int saturated_fat_g;
	private int protein_g;
}
