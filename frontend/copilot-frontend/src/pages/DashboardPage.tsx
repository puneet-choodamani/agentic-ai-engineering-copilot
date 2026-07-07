
import { CircularProgress, Typography, Grid, Box, Button } from "@mui/material";
import { useRepositories } from "../features/repository/hooks/useRepositories";
import RepositoryCard from "../features/repository/components/RepositoryCard";
import UploadFileIcon from "@mui/icons-material/UploadFile";
import { useState } from "react";
import UploadRepositoryDialog from "../features/repository/components/UploadRepositoryDialog";

export default function DashboardPage() {

    const { data, isLoading } = useRepositories();
    const [uploadOpen, setUploadOpen] = useState(false);

    if (isLoading) {

        return <CircularProgress />

    }

    return (
        <>
            <Box

                sx={{
                    display: "flex",
                    justifyContent: "space-between",
                    alignItems: "center",
                    mb: 3,

                }}>
                <Typography
                    variant="h4"
                    gutterBottom
                >
                    Repositories
                </Typography>

                <Typography
                    variant="body2"
                    color="text.secondary"
                >
                    Manage your AI repositories
                </Typography>

                <Button
                    variant="contained"
                    startIcon={<UploadFileIcon />}
                    onClick={() => setUploadOpen(true)}>
                    Upload Repository
                </Button>
            </Box>


            <Grid
                container
                spacing={3}
            >

                {data?.map(repository => (

                    <Grid
                        key={repository.id}
                        size={{ xs: 12, md: 6, lg: 4 }}
                    >

                        <RepositoryCard repository={repository} />

                    </Grid>

                ))}

            </Grid>

            <UploadRepositoryDialog
                open={uploadOpen}
                onClose={() => setUploadOpen(false)}
            />



        </>
    );
}




