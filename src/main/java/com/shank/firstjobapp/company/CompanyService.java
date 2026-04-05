package com.shank.firstjobapp.company;

import java.util.List;

public interface CompanyService {

	List<Company> getAllCompanies();

	boolean updateCompany(Long id, Company updatedCompany);

	void createCompany(Company company);
	
	boolean deleteCompanyById(Long Id);
	
	Company getCompanyById(Long Id);

}
