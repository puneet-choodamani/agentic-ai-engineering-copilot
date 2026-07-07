package com.puneet.copilot.ai.context;

import com.puneet.copilot.shared.dto.AgentStep;
import com.puneet.copilot.shared.dto.AgentTool;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AgentExecution {

    private final ThreadLocal<List<AgentStep>> steps =
            ThreadLocal.withInitial(ArrayList::new);

    public void record( AgentTool tool, String description) {

        steps.get().add(
                new AgentStep(tool, description)
        );

    }

    public List<AgentStep> steps() {

        return List.copyOf(steps.get());

    }

    public void clear() {

        steps.remove();

    }

}