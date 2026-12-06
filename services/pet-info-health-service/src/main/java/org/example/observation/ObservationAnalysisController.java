package org.example.observation;

import jakarta.validation.Valid;
import org.example.observation.dto.ObservationAnalysisRequest;
import org.example.observation.dto.ObservationAnalysisResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/observations")
public class ObservationAnalysisController {
    private final ObservationAnalysisService analysisService;

    public ObservationAnalysisController(ObservationAnalysisService analysisService){
        this.analysisService = analysisService;
    }

    @PostMapping("/analyze")
    public ObservationAnalysisResult analyze(@Valid @RequestBody ObservationAnalysisRequest request){
        return analysisService.analyze(request);
    }
}
