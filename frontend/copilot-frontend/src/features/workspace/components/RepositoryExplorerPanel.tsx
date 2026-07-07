import { Paper } from "@mui/material";
import RepositoryExplorer from "./RepositoryExplorer";


interface Props {
    onPrompt: (className: string) => void;
}

export default function RepositoryExplorerPanel({ onPrompt }: Props) {
    return (
        <Paper
            sx={{
                width: 260,
                p: 2,
            }}
        >
            <RepositoryExplorer onPrompt={onPrompt} />
        </Paper>

    );
}