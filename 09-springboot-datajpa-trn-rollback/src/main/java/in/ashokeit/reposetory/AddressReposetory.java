package in.ashokeit.reposetory;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.ashokeit.entity.Address;

@Repository
public interface AddressReposetory extends JpaRepository<Address, Serializable>{

}
