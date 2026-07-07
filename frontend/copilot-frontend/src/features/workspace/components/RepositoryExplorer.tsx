import { Divider, Typography } from "@mui/material";
import { useParams } from "react-router-dom";


import { useRepositoryClasses } from "../hooks/useRepositoryClasses";
import { useState } from "react";
import {
    List,
    ListItem,
    ListItemButton,
    ListItemIcon,
    ListItemText,
    IconButton,
    Menu,
    MenuItem
} from "@mui/material";

import MoreVertIcon from "@mui/icons-material/MoreVert";
import DescriptionIcon from "@mui/icons-material/Description";
import SmartToyIcon from "@mui/icons-material/SmartToy";
import SchemaIcon from "@mui/icons-material/Schema";
import AccountTreeIcon from "@mui/icons-material/AccountTree";
import HubIcon from "@mui/icons-material/Hub";
import ScienceIcon from "@mui/icons-material/Science";


interface Props {

    onPrompt: (className: string) => void;

}
export default function RepositoryExplorer({ onPrompt }: Props) {

    const { repositoryId } = useParams();

    const [anchorEl, setAnchorEl] =
        useState<null | HTMLElement>(null);

    const [selectedClass, setSelectedClass] =
        useState("");

    const { data, isLoading, error } =
        useRepositoryClasses(repositoryId!);

    if (isLoading) {
        return <Typography>Loading...</Typography>;
    }

    if (error) {
        return <Typography>Error loading classes</Typography>;
    }

    const handleMenuOpen = (
        event: React.MouseEvent<HTMLElement>,
        className: string
    ) => {

        setAnchorEl(event.currentTarget);

        setSelectedClass(className);

    };

    const handleClose = () => {

        setAnchorEl(null);

    };

    return (
        <>
            <Typography variant="h6">
                ✨ AI Actions
            </Typography>

            <List>

                {data?.map(className => (

                    <ListItem
                        key={className}
                        disablePadding
                    >

                        <ListItemButton>

                            <ListItemIcon>

                                <DescriptionIcon />

                            </ListItemIcon>

                            <ListItemText
                                primary={className}
                            />

                        </ListItemButton>

                        <IconButton

                            onClick={(event) =>
                                handleMenuOpen(
                                    event,
                                    className
                                )
                            }

                        >

                            <MoreVertIcon />

                        </IconButton>

                    </ListItem>

                ))}

            </List>

            <Menu
                anchorEl={anchorEl}
                open={Boolean(anchorEl)}
                onClose={handleClose}
            >
                <MenuItem disabled>

                    <Typography
                        variant="caption"
                        fontWeight={600}
                    >
                        AI Actions
                    </Typography>

                </MenuItem>

                <Divider />

                <MenuItem
                    onClick={() => {
                        onPrompt(`Read the source code of ${selectedClass} using the available tools.

Explain:

- Responsibilities
- Important methods
- Dependencies
- Architectural layer
- How it collaborates with other classes`);
                        handleClose();
                    }}
                >
                    <SmartToyIcon
                        fontSize="small"
                        sx={{ mr: 1 }}
                    />

                    Explain Class

                </MenuItem>

                <MenuItem
                    onClick={() => {
                        onPrompt(
                            `Read the source code of ${selectedClass} using the available tools.

Then generate a Mermaid sequence diagram that illustrates the interaction between TaskController and the other classes it collaborates with.

Return the answer as a Mermaid code block followed by a short explanation.`
                        );
                        handleClose();
                    }}
                >
                    <SchemaIcon
                        fontSize="small"
                        sx={{ mr: 1 }}
                    />

                    Generate Sequence Diagram

                </MenuItem>

                <MenuItem
                    onClick={() => {
                        onPrompt(
                            `Read the source code of ${selectedClass} using the available tools.
                            Read the source code of TaskController using the available tools.

Generate a Mermaid sequence diagram.

Rules:
- Return a valid Mermaid code block.
- Start with mermaid
- End with 
- Do not say you cannot generate diagrams.
- After the Mermaid block, provide a short explanation.
Output format:

mermaid
sequenceDiagram
...

Then explain the diagram in 2-3 sentences.

`
                        );
                        handleClose();
                    }}
                >
                    <AccountTreeIcon
                        fontSize="small"
                        sx={{ mr: 1 }}
                    />

                    Generate Reference Tree

                </MenuItem>

                <MenuItem
                    onClick={() => {
                        onPrompt(
                            `Read the source code of ${selectedClass}.

Explain:

- responsibility
- dependencies
- architectural layer
- design pattern
- collaboration with other classes`
                        );
                        handleClose();
                    }}
                >
                    <HubIcon
                        fontSize="small"
                        sx={{ mr: 1 }}
                    />

                    Explain Architecture Role

                </MenuItem>

                <MenuItem
                    onClick={() => {
                        onPrompt(
                            `Read the source code of ${selectedClass} using the available tools.

Generate comprehensive JUnit 5 test cases using Mockito.

Include positive and negative scenarios.`
                        );
                        handleClose();
                    }}
                >
                    <ScienceIcon
                        fontSize="small"
                        sx={{ mr: 1 }}
                    />

                    Generate Unit Tests

                </MenuItem>

            </Menu>
        </>
    );
}