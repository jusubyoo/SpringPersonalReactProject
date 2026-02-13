package com.sist.web.dto;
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
public interface CoffeeDTO {
	public interface list {
		public String getId();
		public String getCategory();
		public String getMenu();
		public String getImage();
	}
	
	public interface detail {
		public int getId();
		public int getCal();
		public int getCaf();
		public int getSodium();
		public int getSugar();
		public int getFat();
		public int getProtein();
	}
}
