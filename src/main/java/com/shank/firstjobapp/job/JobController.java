package com.shank.firstjobapp.job;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shank.firstjobapp.company.Company;

@RestController
@RequestMapping("/jobs")
public class JobController {

	private JobService jobService;

	public JobController(JobService jobService) {
		this.jobService = jobService;
	}

	@GetMapping
	public ResponseEntity<List<Job>> findAll() {
		return ResponseEntity.ok(jobService.findAll());

	}

	@PostMapping
	public ResponseEntity<String> createJob(@RequestBody Job job) {
		jobService.createJob(job);
		Company company = job.getCompany();
		return new ResponseEntity<>("job added successfully", HttpStatus.OK);

	}

	@GetMapping("/{id}")
	public ResponseEntity<Job> getJobById(@PathVariable("id") Long id) {

		Job job = jobService.getJobById(id);

		if (job != null) {
			return new ResponseEntity<>(job, HttpStatus.OK);
		}

		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteJobById(@PathVariable("id") Long id) {

		boolean deleted = jobService.deleteJobById(id);

		if (deleted) {
			return new ResponseEntity<>("job deleted successfully", HttpStatus.OK);
		}

		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}

//	@RequestMapping(value = "/jobs/{id}", method = RequestMethod.PUT)
	@PutMapping("/{id}")
	public ResponseEntity<String> updateJobById(@PathVariable("id") Long id, @RequestBody Job updatedJob) {

		boolean updated = jobService.updateJobById(id, updatedJob);

		if (updated) {
			return new ResponseEntity<>("job updated successfully", HttpStatus.OK);
		}

		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}

}
