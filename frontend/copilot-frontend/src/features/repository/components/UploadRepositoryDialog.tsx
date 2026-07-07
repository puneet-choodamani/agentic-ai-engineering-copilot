import {
    Button,
    Dialog,
    DialogActions,
    DialogContent,
    DialogTitle,
    Typography
} from "@mui/material";

import { useState } from "react";

import { useUploadRepository } from "../hooks/useUploadRepository";


interface Props {
    open: boolean;
    onClose: () => void;
}


export default function UploadRepositoryDialog({ open, onClose }: Props) {

    const [selectedFile, setSelectedFile] = useState<File | null>(null);
    const uploadMutation = useUploadRepository();



    return (
        <Dialog
            open={open}
            onClose={onClose}
            maxWidth="sm"
            fullWidth>

            <DialogTitle>Upload Repository</DialogTitle>
            <DialogContent>

                <Button
                    component="label"
                    variant="outlined"
                    fullWidth
                >

                    Choose ZIP File

                    <input
                        hidden
                        type="file"
                        accept=".zip"
                        onChange={(event) => {

                            if (event.target.files?.length) {

                                setSelectedFile(event.target.files[0]);

                            }

                        }}
                    />

                </Button>

                {selectedFile && (
                    <Typography
                        variant="body2"
                        color="text.secondary"
                        sx={{ mt: 2 }}
                    >
                        {selectedFile.name} ({(selectedFile.size / 1024 / 1024).toFixed(2)} MB)
                    </Typography>
                )}

            </DialogContent>
            <DialogActions>
                <Button onClick={onClose}>Cancel</Button>
                <Button
                    variant="contained"
                    disabled={!selectedFile || uploadMutation.isPending}
                    onClick={() => {

                        if (!selectedFile) {

                            return;

                        }

                        uploadMutation.mutate(selectedFile, {

                            onSuccess: () => {

                                setSelectedFile(null);

                                onClose();

                            }

                        });

                    }}
                >

                    Upload

                </Button>
            </DialogActions>
        </Dialog>
    );

}