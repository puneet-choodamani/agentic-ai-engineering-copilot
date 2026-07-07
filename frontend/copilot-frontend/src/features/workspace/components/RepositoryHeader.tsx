import { Paper, Typography } from "@mui/material";


interface Props {
    repositoryId: string;
}


export default function RepositoryHeader({ repositoryId }: Props) {

    return (
        <Paper sx={{
            p: 2,
        }}>
            <Typography variant="h5">
                Repository Workspace
            </Typography>

            <Typography variant="body2"
                color="text.secondary">
                Repository ID: {repositoryId}
            </Typography>
        </Paper>
    );

}