package realmtech.com.magalums.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import realmtech.com.magalums.entity.Channel;

public interface ChannelRepository extends JpaRepository<Channel,Long> {
}
