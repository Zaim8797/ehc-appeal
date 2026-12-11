
package com.example.ehc_appeal.service;

import com.example.ehc_appeal.client.EicApiClient;
import com.example.ehc_appeal.model.Appeal;
import com.example.ehc_appeal.model.AwardCaseResponse;
import com.example.ehc_appeal.repository.AppealRepository;
import org.springframework.stereotype.Service;

@Service
public class AppealService {

    private final EicApiClient eicApiClient;
    private final AppealRepository appealRepository;

    public AppealService(
            EicApiClient eicApiClient,
            AppealRepository appealRepository) {
        this.eicApiClient = eicApiClient;
        this.appealRepository = appealRepository;
    }

    public AwardCaseResponse verifyAward(String awardNumber) {
        return eicApiClient.getAward(awardNumber);
    }

    public Appeal registerAppeal(Appeal appeal) {
        return appealRepository.save(appeal);
    }
}
