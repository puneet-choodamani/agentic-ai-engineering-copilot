import { Box, Toolbar } from "@mui/material";
import { Outlet } from "react-router-dom";

import Header from "./Header";
import Sidebar from "./Sidebar";

export default function MainLayout() {

    return (

        <Box
            sx={{
                display: "flex",
                flexDirection: "column",
                height: "100vh",
            }}
        >

            <Header />

            <Box
                sx={{
                    display: "flex",
                    flexGrow: 1,
                }}
            >
                <Sidebar />

                <Box
                    component="main"
                    sx={{
                        flexGrow: 1,
                        p: 3,
                        overflow: "auto",
                    }}
                >
                    {/* Spacer for fixed AppBar */}
                    <Toolbar />

                    <Outlet />

                </Box>

            </Box>

        </Box>
    );
}