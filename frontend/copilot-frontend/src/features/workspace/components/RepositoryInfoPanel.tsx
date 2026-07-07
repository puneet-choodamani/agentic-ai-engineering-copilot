import { Box, Paper, Stack, Typography, Chip, Divider } from "@mui/material";
import { useRepository } from "../../repository/hooks/useRepository";
import { RepositoryStatus } from "../../repository/api/repositoryStatus"

interface Props {
    repositoryId: string;
}

export default function RepositoryInfoPanel({ repositoryId }: Props) {
    const { data, isLoading } = useRepository(repositoryId);

    if (isLoading) {

        return <Paper sx={{ width: 280, p: 2 }}>

            Loading...

        </Paper>;

    }

    return (
        <Paper sx={{ width: 280, p: 2 }}>

            <Typography variant="h6" gutterBottom>

                Repository Information

            </Typography>

            <Divider sx={{ mb: 2 }} />

            <Stack spacing={2}>

                <Box>

                    <Typography
                        variant="caption"
                        color="text.secondary"
                    >
                        Name
                    </Typography>

                    <Typography>
                        {data?.repositoryName}
                    </Typography>

                </Box>

                <Box>

                    <Typography
                        variant="caption"
                        color="text.secondary"
                    >
                        Status
                    </Typography>

                    <Chip
                        label={data?.status}
                        color={
                            data?.status === RepositoryStatus.INDEXED
                                ? "success"
                                : "warning"
                        }
                    />

                </Box>

                <Box>

                    <Typography
                        variant="caption"
                        color="text.secondary"
                    >
                        Files
                    </Typography>

                    <Typography>

                        {data?.fileCount}

                    </Typography>

                </Box>

                <Box>

                    <Typography
                        variant="caption"
                        color="text.secondary"
                    >
                        Segments
                    </Typography>

                    <Typography>

                        {data?.segmentCount}

                    </Typography>

                     <Typography
                        variant="caption"
                        color="text.secondary"
                    >
                        Indexed
                    </Typography>

                    <Typography>

                        {data?.indexedAt}

                    </Typography>

                </Box>

            </Stack>

        </Paper>
    );

}