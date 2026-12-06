package org.example.observation;
import org.example.observation.dto.ObservationAnalysisRequest;
import org.example.observation.dto.ObservationAnalysisResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ObservationAnalysisService {
    private final RestClient restClient;

    public ObservationAnalysisService(@Value("${llm.service.url:http://localhost:8000}") String llmServiceUrl){
        this.restClient = RestClient.builder().baseUrl(llmServiceUrl).build();
    }

    public ObservationAnalysisResult analyze(ObservationAnalysisRequest request){
        return restClient.post().uri("/analyze").body(request).retrieve().body(ObservationAnalysisResult.class);
    }
}
