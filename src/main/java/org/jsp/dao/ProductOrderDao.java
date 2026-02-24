
package org.jsp.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Orderr;
import org.jsp.dto.Product;

public class ProductOrderDao {
	private EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("onetomany_bi");
	private EntityManager entityManager = entityManagerFactory.createEntityManager();
	private EntityTransaction entityTransaction = entityManager.getTransaction();

	public void saveOrder(Orderr order) {
		entityTransaction.begin();
		entityManager.persist(order);
		entityTransaction.commit();
	}
	
	public void saveProducts(List<Product> products) {
	    EntityTransaction transaction = entityManager.getTransaction();
	    transaction.begin();
	    
	    for (Product p : products) {
	        entityManager.persist(p); // Persist each individual product
	    }
	    
	    transaction.commit();
	}
	
	public void findOrderById(int id)
	{
		Orderr order=entityManager.find(Orderr.class, id);
		if(order!=null)
			System.out.println(order);
		else
			System.out.println("Order Not Found ");
	}
	public void findProductById(int id)
	{
		Product product=entityManager.find(Product.class, id);
		if(product!=null)
			System.out.println(product);
		else
			System.out.println("Product Not Found ");
	}
	
	public void removeProduct(int oid,int pid)
	{
		Product pro=null;
		Orderr order=entityManager.find(Orderr.class, oid);
		if(order!=null)
		{
			
			List<Product> products=order.getProducts();
			ListIterator<Product> li=products.listIterator();
			
			while(li.hasNext())
			{
				Product p=li.next();
				if(pid==p.getId())
				{
					pro=p;
					li.remove();
				}
			}
			
			
			entityTransaction.begin();
			entityManager.merge(order);
			entityTransaction.commit();
			
			entityTransaction.begin();
			entityManager.remove(pro);
			entityTransaction.commit();
			System.out.println("Product removed Successfully");
		}
		else
			System.out.println("Order not Found");	
	}
	public void addProduct(int id,Product product)
	{
		
		Orderr order=entityManager.find(Orderr.class, id);
		if(order!=null)
		{
			List<Product> products=order.getProducts();
			products.add(product);
			entityTransaction.begin();
			entityManager.merge(order);
			entityTransaction.commit();
			System.out.println("added Successfully");
		}
		else
			System.out.println("Not Found");
	}
}
