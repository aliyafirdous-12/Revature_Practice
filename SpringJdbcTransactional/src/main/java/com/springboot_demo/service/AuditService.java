package com.springboot_demo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.springboot_demo.repository.BankRepository;


@Service
public class AuditService {
		
		private BankRepository bankRepository;
		
		public AuditService(BankRepository bankRepository) {
			this.bankRepository = bankRepository;
			
		}
		
		@Transactional(propagation = Propagation.REQUIRES_NEW)
		public void log(String message) {
			bankRepository.insertAudit(message);
		}

}