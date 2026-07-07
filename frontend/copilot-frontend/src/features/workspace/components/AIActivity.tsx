
import { Stack, Typography } from "@mui/material";
import type { AgentStep } from "../types/AgentStep";
import { TOOL_INFO } from "../constants/toolInfo";

interface Props {
    steps: AgentStep[];
}

export default function AIActivity({

    steps

}: Props) {




    return (

        <Stack
            spacing={1}
            sx={{ mb: 2 }}
        >

            <Typography
                variant="subtitle2"
            >

                🧠 Agent Execution

            </Typography>

            {steps.map((step) => (



                <Stack
                    direction="row"
                    spacing={1}
                    sx={{
                        display: "flex",
                        alignItems: "center"
                    }}
                >

                    {TOOL_INFO[step.tool].icon}

                    <div>

                        <Typography fontWeight={600}>
                            {TOOL_INFO[step.tool].label}
                        </Typography>

                        <Typography
                            variant="caption"
                            color="text.secondary"
                        >
                            {step.description}
                        </Typography>

                    </div>

                </Stack>

            ))}

        </Stack>

    );

}