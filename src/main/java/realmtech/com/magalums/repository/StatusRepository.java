package realmtech.com.magalums.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import realmtech.com.magalums.entity.Status;

public interface StatusRepository extends JpaRepository<Status, Long> {
}
