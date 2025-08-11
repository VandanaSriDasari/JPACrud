package com.dvs.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.dvs.beans.MovieBean;
import com.dvs.entity.MovieEntity;

public class MovieDAOImpl implements MovieDAO {

	@Override
	public MovieBean findMovie(Integer id) {
		MovieBean movieBean = null;
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("unit1");
		EntityManager em=emf.createEntityManager();
		

		MovieEntity movieEntity = em.find(MovieEntity.class, id);

		if(movieEntity!=null)
			movieBean = convertEntitytoBean(movieEntity);

		em.close();
		emf.close();
		return movieBean;
	}

	@Override
	public int addMovie(MovieBean movieBean) {
		// TODO Auto-generated method stub
		int id=0;
		MovieEntity movieEntity = convertBeantoEntity(movieBean);
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("unit1");
		EntityManager em=emf.createEntityManager();
		em.getTransaction().begin();
		em.persist(movieEntity);
		em.getTransaction().commit();

		id = movieEntity.getId();
		em.close();
		emf.close();
		return id;
	}



	private MovieEntity convertBeantoEntity(MovieBean movieBean) {
		// TODO Auto-generated method stub
		MovieEntity entity = new MovieEntity();
		entity.setName(movieBean.getName());
		return entity ;
	}

	private MovieBean convertEntitytoBean(MovieEntity movieEntity) {
		MovieBean bean = new MovieBean();
		bean.setId(movieEntity.getId());
		bean.setName(movieEntity.getName());
		return bean;

	}

	@Override
	public MovieBean updateMovie(MovieBean movieBean) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("unit1");
		EntityManager em=emf.createEntityManager();
		MovieEntity movieEntity = em.find(MovieEntity.class, movieBean.getId());
		if(movieEntity!=null) {
		em.getTransaction().begin();
		
		movieEntity.setName(movieBean.getName());
		em.getTransaction().commit();
		movieBean = convertEntitytoBean(movieEntity);
		}

		em.close();
		emf.close();
		return movieBean;
	}

	@Override
	public MovieBean deleteMovie(int id) {
		// TODO Auto-generated method stub
		MovieBean bean=null;
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("unit1");
		EntityManager em=emf.createEntityManager();

		MovieEntity movieEntity = em.find(MovieEntity.class, id);
		
		if(movieEntity!=null) {
			em.getTransaction().begin();
			em.remove(movieEntity);
			em.getTransaction().commit();
			bean= convertEntitytoBean(movieEntity);
		}
		
		em.close();
		emf.close();
		return bean;
	}
}
