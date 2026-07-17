package com.yaswanth.mobile.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.yaswanth.mobile.model.Mobile;
import com.yaswanth.mobile.repository.MobileRepository;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class MobileController {
	@Autowired
	MobileRepository mobileRepo;

	// http://localhost:6300/insertMobile

	@PostMapping("insertMobile") // rest End point
	Mobile insertdata(@RequestBody Mobile mobile) {

		return mobileRepo.save(mobile);

	}

	// http://localhost:6300/getAllMobile
	@GetMapping("getAllMobile")
	List<Mobile> getAllMobiles() {
		return mobileRepo.findAll();
	}

	// http://localhost:6300/updateMobile
	@PutMapping("updateMobile")
	public Mobile updateMobile(@RequestBody Mobile mobile) {

		if (mobile.getId() == 0 || !mobileRepo.existsById(mobile.getId())) {
			throw new RuntimeException("Mobile ID not found for update");
		}

		return mobileRepo.save(mobile);
	}

	// http://localhost:6300/updateMobilePrice/1/18000
	@PatchMapping("updateMobilePrice/{id}/{price}")
	public Mobile updateMobilePrice(@PathVariable int id, @PathVariable double price) {

		Mobile mobile = mobileRepo.findById(id).orElse(null);

		if (mobile != null) {
			mobile.setPrice(price);
			return mobileRepo.save(mobile);
		}

		return null;
	}

	// http://localhost:6300/deleteMobile/15
	@DeleteMapping("deleteMobile/{id}")
	public String deleteMobile(@PathVariable int id) {
		mobileRepo.deleteById(id);
		return "Mobile Deleted Successfully";
	}

}
