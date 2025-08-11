package com.dvs.service;

import com.dvs.beans.MovieBean;
import com.dvs.dao.MovieDAO;
import com.dvs.dao.MovieDAOImpl;

public class MovieServiceImpl implements MovieService {
	
	MovieDAO movieDao= new MovieDAOImpl();

	@Override
	public int addMovie(MovieBean movieBean) {
		// TODO Auto-generated method stub
		return movieDao.addMovie(movieBean);
	}

	@Override
	public MovieBean findMovie(Integer id) {
		// TODO Auto-generated method stub
		return movieDao.findMovie(id);
	}

	@Override
	public MovieBean updateMovie(MovieBean movieBean) {
		// TODO Auto-generated method stub
		return movieDao.updateMovie(movieBean);
	}

	@Override
	public MovieBean deleteMovie(int id) {
		// TODO Auto-generated method stub
		return movieDao.deleteMovie(id);
	}

	
	

}
