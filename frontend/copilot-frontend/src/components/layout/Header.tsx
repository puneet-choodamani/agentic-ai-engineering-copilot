import {
    AppBar,
    Box,
    IconButton,
    Toolbar,
    Typography
} from "@mui/material";

import SmartToyIcon from "@mui/icons-material/SmartToy";
import NotificationsNoneIcon from "@mui/icons-material/NotificationsNone";
import AccountCircleIcon from "@mui/icons-material/AccountCircle";

export default function Header() {

    return (
        <AppBar
            position="fixed"
            elevation={1}
            color="inherit"
        >
            <Toolbar>

                <SmartToyIcon
                    color="primary"
                    sx={{ mr: 1 }}
                />

                <Typography
                    variant="h6"
                    sx={{
                        fontWeight: 600
                    }}
                >
                    AI Engineering Copilot
                </Typography>

                <Box sx={{ flexGrow: 1 }} />

                <IconButton>
                    <NotificationsNoneIcon />
                </IconButton>

                <IconButton>
                    <AccountCircleIcon />
                </IconButton>

            </Toolbar>
        </AppBar>
    );
}