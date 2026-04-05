package com.shank.firstjobapp.review.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.shank.firstjobapp.company.Company;
import com.shank.firstjobapp.company.CompanyService;
import com.shank.firstjobapp.review.Review;
import com.shank.firstjobapp.review.ReviewRepository;
import com.shank.firstjobapp.review.ReviewService;

@Service
public class ReviewServiceImpl implements ReviewService {

	private ReviewRepository reviewRepository;

	private CompanyService companyService;

	public ReviewServiceImpl(ReviewRepository reviewRepository, CompanyService companyService) {
		this.reviewRepository = reviewRepository;
		this.companyService = companyService;
	}

	@Override
	public List<Review> getAllReviews(Long companyId) {
		List<Review> reviews = reviewRepository.findAll();
		return reviews;
	}

	public boolean addReview(Long companyId, Review review) {
		Company company = companyService.getCompanyById(companyId);
		if (company != null) {
			review.setCompany(company);
			reviewRepository.save(review);
			return true;
		}

		return false;
	}

	@Override
	public Review getReview(Long companyId, Long reviewId) {
		List<Review> reviews = reviewRepository.findByCompanyId(companyId);
		return reviews.stream().filter(review -> review.getId().equals(reviewId)).findFirst().orElse(null);
	}

	@Override
	public boolean getReview(Long companyId, Long reviewId, Review updateReview) {
		if (companyService.getCompanyById(companyId) != null) {
			updateReview.setCompany(companyService.getCompanyById(companyId));
			updateReview.setId(reviewId);
			reviewRepository.save(updateReview);
			return true;
		} else {
			return false;
		}

	}

	@Override
	public boolean deleteReview(Long companyId, Long reviewId) {
		if (companyService.getCompanyById(companyId) != null && reviewRepository.existsById(reviewId)) {
			Review review = reviewRepository.findById(reviewId).orElse(null);
			Company company = review.getCompany();
			company.getReviews().remove(review);
			review.setCompany(null);
			companyService.updateCompany(companyId, company);
			reviewRepository.deleteById(reviewId);
			return true;
		}
		return false;
	}
}
