package org.pkp.factory;
import lombok.RequiredArgsConstructor;
import org.pkp.processor.RiskProcessor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class RiskProcessorFactory {

    private final Map<String, RiskProcessor> processors;

    public RiskProcessor getProcessor(String riskType) {

        RiskProcessor processor = processors.get(riskType);

        if(processor == null) {
            throw new RuntimeException(
                    "Invalid Risk Type : " + riskType);
        }

        return processor;
    }
}