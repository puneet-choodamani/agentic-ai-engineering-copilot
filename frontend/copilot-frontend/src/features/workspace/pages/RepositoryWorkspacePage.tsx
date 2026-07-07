import { Box } from "@mui/material";
import { useParams } from "react-router-dom";

import RepositoryHeader from "../components/RepositoryHeader";
import RepositoryExplorerPanel from "../components/RepositoryExplorerPanel";
import ChatPanel from "../components/ChatPanel";
import RepositoryInfoPanel from "../components/RepositoryInfoPanel";
import { useState } from "react";

export default function RepositoryWorkspacePage() {

    const { repositoryId } = useParams();

    const [draftPrompt, setDraftPrompt] =
        useState("");

    return (

        <Box
            sx={{
                display: "flex",
                flexDirection: "column",
                height: "100%",
            }}
        >

            <RepositoryHeader repositoryId={repositoryId!} />

            <Box
                sx={{
                    display: "flex",
                    flexGrow: 1,
                    gap: 2,
                    mt: 2,
                }}
            >

                <RepositoryExplorerPanel
                    onPrompt={setDraftPrompt}
                />

                <ChatPanel
                    draftPrompt={draftPrompt}
                />
                <RepositoryInfoPanel
                    repositoryId={repositoryId!}
                />

            </Box>

        </Box>

    );

}