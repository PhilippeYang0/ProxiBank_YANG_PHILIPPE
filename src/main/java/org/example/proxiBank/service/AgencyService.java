package org.example.proxiBank.service;

import lombok.AllArgsConstructor;
import org.example.proxiBank.repository.AgencyRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AgencyService {
    final AgencyRepository agencyRepository;

}
