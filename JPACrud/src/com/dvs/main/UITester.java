package com.dvs.main;

import com.dvs.beans.MovieBean;
import com.dvs.service.MovieService;
import com.dvs.service.MovieServiceImpl;

public class UITester {

	
	public static void main(String[] args) {
		

		MovieService movieService = new MovieServiceImpl();
		//addMovie(movieService);
		//findMovie(movieService);
		//updateMovie(movieService);
		deleteMovie(movieService);
	}

	private static void deleteMovie(MovieService movieService) {
		// TODO Auto-generated method stub
		int id=1;
		MovieBean bean = movieService.deleteMovie(id);
		if(bean!=null) {
			System.err.println(bean);
			System.out.println("row deleted");}
		else {
			System.out.println(id+" id does not exist");
		}
	}

	private static void updateMovie(MovieService movieService) {
		// TODO Auto-generated method stub
		MovieBean bean = new MovieBean();
		bean.setId(3);
		bean.setName("Pushpa");
		bean = movieService.updateMovie(bean);
		if(bean!=null)
			System.out.println(bean);
		
	}

	private static void findMovie(MovieService movieService) {
		// TODO Auto-generated method stub
		
		int id = 1;
		MovieBean mbean = movieService.findMovie(id);
		if(mbean!=null)
			System.out.println(mbean);
		else
			System.err.println("No records found");
		
		
	}
	

	private static void addMovie(MovieService movieService) {
		// TODO Auto-generated method stub
		int rows=0;
		MovieBean mbean= new MovieBean();
		mbean.setName("RRR");
		
		 rows = movieService.addMovie(mbean);
		
		if(rows>0) {
			System.out.println(rows+" rows added");
		}
		
		
	}

}
