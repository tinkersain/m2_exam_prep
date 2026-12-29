package com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.model.Membership;

@Repository
public interface MembershipRepository extends JpaRepository<Membership, String> {

	List<Membership> findByBenefitsContaining(String benefit);

	List<Membership> findByMembershipTypeAndMonthlyAccessHoursGreaterThan(String membershipType, int monthlyAccessHours);

	@Query("select m.membershipType, count(m) from Membership m group by m.membershipType")
	List<Object[]> countTypeWise();
}
