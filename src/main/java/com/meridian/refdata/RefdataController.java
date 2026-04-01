package com.meridian.refdata;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/refdata")
public class RefdataController {

    private static final Logger log = LoggerFactory.getLogger(RefdataController.class);

    @Autowired
    private RefdataPublisher refdataPublisher;

    @PostMapping("/ssi")
    public ResponseEntity<Map<String, String>> publishSsi(@RequestBody String ssiJson) {
        log.info("Received SSI update request");
        refdataPublisher.publishSsiUpdate(ssiJson);
        return ResponseEntity.ok(Map.of("status", "published", "topic", "REFDATA.SSI"));
    }

    @PostMapping("/counterparty")
    public ResponseEntity<Map<String, String>> publishCounterparty(@RequestBody String json) {
        log.info("Received counterparty update request");
        refdataPublisher.publishCounterpartyUpdate(json);
        return ResponseEntity.ok(Map.of("status", "published", "topic", "REFDATA.COUNTERPARTY"));
    }

    @PostMapping("/instrument")
    public ResponseEntity<Map<String, String>> publishInstrument(@RequestBody String json) {
        log.info("Received instrument update request");
        refdataPublisher.publishInstrumentUpdate(json);
        return ResponseEntity.ok(Map.of("status", "published", "topic", "REFDATA.INSTRUMENT"));
    }
}
