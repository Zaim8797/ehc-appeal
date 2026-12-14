
package com.example.ehc_appeal.service;

import com.example.ehc_appeal.client.EicApiClient;
import com.example.ehc_appeal.model.Appeal;
import com.example.ehc_appeal.model.AwardCaseResponse;
import com.example.ehc_appeal.repository.AppealRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.server.ResponseStatusException;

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
        return eicApiClient.getAwardByNumber(awardNumber);
    }


    public Appeal registerAppeal(Appeal appeal) {

        AwardCaseResponse award;

        try {
            award = eicApiClient.getAwardByNumber(
                    appeal.getEicAwardNumber()
            );
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "EIC Award not found"
            );
        }

        appeal.setEicCaseNumber(award.getCaseNumber());

        return appealRepository.save(appeal);
    }

}
