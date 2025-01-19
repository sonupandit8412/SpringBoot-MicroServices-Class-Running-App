package in.ashokeit.reposetory;

import java.io.Serializable;

import org.springframework.data.repository.CrudRepository;

import in.ashokeit.entity.Product;

public interface ProductRepo extends CrudRepository<Product, Serializable>{

}
