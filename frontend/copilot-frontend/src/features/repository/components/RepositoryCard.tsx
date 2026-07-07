import {
    Button,
    Card,
    CardActions,
    CardContent,
    Chip,
    Stack,
    Typography, CardHeader, IconButton,
} from "@mui/material";

import DeleteIcon from "@mui/icons-material/Delete";

import type { Repository } from "../types/Repository";
import { useState } from "react";
import Tooltip from "@mui/material/Tooltip";
import {
    Dialog,
    DialogActions,
    DialogContent,
    DialogContentText,
    DialogTitle,

} from "@mui/material";

import { useDeleteRepository } from "../hooks/useDeleteRepository";
import { RepositoryStatus } from "../api/repositoryStatus";

import { useNavigate } from "react-router-dom";
import { useIndexRepository } from "../hooks/useIndexRepository";





interface Props {
    repository: Repository
}

export default function RepositoryCard({ repository }: Props) {

    const [open, setOpen] = useState(false);
    const deleteMutation = useDeleteRepository();
    const navigate = useNavigate();
    const indexMutation = useIndexRepository();

    const handleDelete = () => {

        deleteMutation.mutate(repository.id, {

            onSuccess: () => {

                setOpen(false);

            }

        });

    };



    const renderActionButton = () => {


        switch (repository.status) {
            case RepositoryStatus.UPLOADED:
                return (
                    <Button
                        fullWidth
                        variant="contained"
                        onClick={() =>
                            indexMutation.mutate(repository.id)
                        }
                    >
                        Index Repository
                    </Button>
                );

            case RepositoryStatus.INDEXING:
                return (
                    <Button
                        fullWidth
                        disabled
                    >
                        Indexing...
                    </Button>
                );
            case RepositoryStatus.INDEXED:
                return (
                    <Button
                        fullWidth
                        variant="contained"
                        onClick={() => {
                            navigate(`/repositories/${repository.id}`);
                        }}>
                            Open Repository

                    </Button>
                );
            case RepositoryStatus.FAILED:
                return (

                    <Button
                        fullWidth
                        color="error"
                        variant="contained"
                        onClick={() => {
                            indexMutation.mutate(repository.id)
                        }}>
                        Retry Indexing

                    </Button>
                );
        }
    }
    return (
        <>
            <Card elevation={2}>
                <CardHeader
                    title={repository.repositoryName}
                    action={
                        <Tooltip
                            title={
                                repository.status === RepositoryStatus.INDEXING
                                    ? "Cannot delete while indexing"
                                    : "Delete repository"
                            }
                        >

                            <span>

                                <IconButton
                                    color="error"
                                    disabled={repository.status === RepositoryStatus.INDEXING}
                                    onClick={() => setOpen(true)}
                                >
                                    <DeleteIcon />
                                </IconButton>

                            </span>

                        </Tooltip>
                    }
                />

                <CardContent>

                    <Stack direction="row" spacing={1} mb={2}>
                        <Chip
                            label={repository.status}
                            color={
                                repository.status === "INDEXED"
                                    ? "success"
                                    : "warning"
                            }></Chip>

                    </Stack>
                    <Typography>
                        Files : {repository.fileCount}
                    </Typography>

                    <Typography>
                        Segments : {repository.segmentCount}
                    </Typography>

                    <Typography
                        variant="body2"
                        color="text.secondary"
                    >
                        Indexed :
                        {" "}
                        {repository.indexedAt
                            ? new Date(repository.indexedAt).toLocaleString()
                            : "-"}
                    </Typography>

                    <CardActions>

                        {renderActionButton()}

                    </CardActions>

                </CardContent>

            </Card>

            <Dialog
                open={open}
                onClose={() => setOpen(false)}
            >

                <DialogTitle>
                    Delete Repository
                </DialogTitle>

                <DialogContent>

                    <DialogContentText>

                        Are you sure you want to delete

                        <strong> {repository.repositoryName}</strong>?

                        <br />

                        This action cannot be undone.

                    </DialogContentText>

                </DialogContent>

                <DialogActions>

                    <Button
                        onClick={() => setOpen(false)}
                    >
                        Cancel
                    </Button>

                    <Button
                        color="error"
                        variant="contained"
                        loading={deleteMutation.isPending}
                        onClick={handleDelete}
                    >
                        Delete
                    </Button>

                </DialogActions>


            </Dialog>

        </>


    )

}