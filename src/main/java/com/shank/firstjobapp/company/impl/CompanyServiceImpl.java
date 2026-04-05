package com.shank.firstjobapp.company.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.shank.firstjobapp.company.Company;
import com.shank.firstjobapp.company.CompanyRepository;
import com.shank.firstjobapp.company.CompanyService;

@Service
public class CompanyServiceImpl implements CompanyService {

	private CompanyRepository companyRepository;

	public CompanyServiceImpl(CompanyRepository companyRepository) {
		this.companyRepository = companyRepository;
	}

	@Override
	public List<Company> getAllCompanies() {
		return companyRepository.findAll();
	}

	@Override
	public boolean updateCompany(Long id, Company updatedCompany) {
		Optional<Company> companyOptional = companyRepository.findById(id);

		if (companyOptional.isPresent()) {
			Company company = companyOptional.get();
			company.setDescription(updatedCompany.getDescription());
			company.setName(updatedCompany.getName());

			return true;

		}

		return false;
	}

	@Override
	public void createCompany(Company company) {
		companyRepository.save(company);
	}

	@Override
	public boolean deleteCompanyById(Long Id) {
		if (companyRepository.existsById(Id)) {
			companyRepository.deleteById(Id);
			return true;
		}
		return false;
	}

	@Override
	public Company getCompanyById(Long Id) {
		return companyRepository.findById(Id).orElse(null);
	}

}
