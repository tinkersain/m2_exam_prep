package com.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exception.InvalidMembershipException;
import com.model.Membership;
import com.repository.MembershipRepository;

@Service
public class MembershipServiceImpl implements IMembershipService{

	@Autowired
	private MembershipRepository membershipRepo;

	public Membership addMembership(Membership membership) {
		return membershipRepo.save(membership);
	}

	public Membership viewMembershipById(String membershipId) throws InvalidMembershipException {
		return membershipRepo.findById(membershipId)
				.orElseThrow(() -> new InvalidMembershipException("Membership not found: " + membershipId));
	}

	public List<Membership> viewMembershipsByBenefit(String benefit) {
		return membershipRepo.findByBenefitsContaining(benefit);
	}

	public List<Membership> viewMembershipsByTypeAndAccessHours(String membershipType, int monthlyAccessHours) {
		return membershipRepo.findByMembershipTypeAndMonthlyAccessHoursGreaterThan(membershipType, monthlyAccessHours);
	}

	public Map<String,Integer> getMembershipCountTypeWise() {
		Map<String,Integer> result = new HashMap<>();
		for (Object[] row : membershipRepo.countTypeWise()) {
			result.put((String) row[0], ((Long) row[1]).intValue());
		}
		return result;
	}

}
