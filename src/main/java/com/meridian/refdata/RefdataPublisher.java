package com.meridian.refdata;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class RefdataPublisher {

    private static final Logger log = LoggerFactory.getLogger(RefdataPublisher.class);

    @Autowired
    @Qualifier("topicJmsTemplate")
    private JmsTemplate topicJmsTemplate;

    public void publishSsiUpdate(String ssiJson) {
        log.info("Publishing SSI update to REFDATA.SSI");
        topicJmsTemplate.convertAndSend("REFDATA.SSI", ssiJson);
    }

    public void publishCounterpartyUpdate(String json) {
        log.info("Publishing counterparty update to REFDATA.COUNTERPARTY");
        topicJmsTemplate.convertAndSend("REFDATA.COUNTERPARTY", json);
    }

    public void publishInstrumentUpdate(String json) {
        log.info("Publishing instrument update to REFDATA.INSTRUMENT");
        topicJmsTemplate.convertAndSend("REFDATA.INSTRUMENT", json);
    }
}
