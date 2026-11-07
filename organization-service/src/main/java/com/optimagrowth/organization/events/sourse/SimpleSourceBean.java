package com.optimagrowth.organization.events.sourse;

import com.optimagrowth.organization.events.model.OrganizationChangeModel;
import com.optimagrowth.organization.utils.UserContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

@Component
public class SimpleSourceBean {

    private final StreamBridge streamBridge;

    private static final String OUTPUT_BINDING = "output";
    private static final Logger logger = LoggerFactory.getLogger(SimpleSourceBean.class);

    public SimpleSourceBean(StreamBridge streamBridge){
        this.streamBridge = streamBridge;
    }

    public void publishOrganizationChange(ActionEnum action, String organizationId){

        logger.debug("Publishing event {} for Organization Id: {}", action, organizationId);

        OrganizationChangeModel change = new OrganizationChangeModel(
                OrganizationChangeModel.class.getTypeName(),
                action.name(),
                organizationId,
                UserContext.getCorrelationId()
        );

        boolean sent = streamBridge.send(OUTPUT_BINDING, change);

        if(!sent){
            logger.error("Failed to send event {} for Organization Id: {}", action, organizationId);
        }
        else {
            logger.info("Event {} published successfully for Organization Id: {}", action, organizationId);
        }
    }

}
