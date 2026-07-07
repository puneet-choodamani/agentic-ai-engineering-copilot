import { Routes, Route } from "react-router-dom";

import MainLayout from "../components/layout/MainLayout";

import DashboardPage from "../pages/DashboardPage";

import SettingsPage from "../pages/SettingsPage";
import RepositoryWorkspacePage from "../features/workspace/pages/RepositoryWorkspacePage";




export default function AppRoutes() {

    return (
        <Routes>
            <Route element={<MainLayout />}>
                <Route path="/" element={<DashboardPage />} />
                <Route path="/settings" element={<SettingsPage />} />
                <Route
                    path="/repositories/:repositoryId"
                    element={<RepositoryWorkspacePage />}
                />
            </Route>
        </Routes>
    );

}