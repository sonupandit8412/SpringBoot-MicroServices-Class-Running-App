package in.ashokeit.reposetory;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokeit.Entity.OrderDetailsEntity;

public interface OrderDetailsReposetory extends JpaRepository<OrderDetailsEntity, Serializable>{

}
