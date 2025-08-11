package com.dvs.dao;

import com.dvs.beans.MovieBean;

public interface MovieDAO  {

	public int addMovie(MovieBean movieBean);
	public MovieBean findMovie(Integer id);
	public MovieBean updateMovie(MovieBean movieBean);
	public MovieBean deleteMovie(int id);
}
