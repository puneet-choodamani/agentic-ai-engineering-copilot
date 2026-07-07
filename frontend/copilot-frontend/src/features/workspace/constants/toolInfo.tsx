import SearchIcon from "@mui/icons-material/Search";
import DescriptionIcon from "@mui/icons-material/Description";
import FolderIcon from "@mui/icons-material/Folder";
import FunctionsIcon from "@mui/icons-material/Functions";
import SmartToyIcon from "@mui/icons-material/SmartToy";

import { AgentTool } from "../types/AgentTool";

export const TOOL_INFO = {

    [AgentTool.FIND_CLASS]: {

        label: "Find Class",

        icon: <SearchIcon fontSize="small" />

    },

    [AgentTool.READ_CLASS]: {

        label: "Read Class",

        icon: <DescriptionIcon fontSize="small" />

    },

    [AgentTool.LIST_CLASSES]: {

        label: "List Classes",

        icon: <FolderIcon fontSize="small" />

    },

    [AgentTool.FIND_METHOD]: {

        label: "Find Method",

        icon: <FunctionsIcon fontSize="small" />

    },

    [AgentTool.READ_METHOD]: {

        label: "Read Method",

        icon: <DescriptionIcon fontSize="small" />

    },

    [AgentTool.REPOSITORY_INFO]: {

        label: "Repository Info",

        icon: <FolderIcon fontSize="small" />

    },

    [AgentTool.GEMINI]: {

        label: "Gemini",

        icon: <SmartToyIcon fontSize="small" />

    },
    [AgentTool.LIST_METHODS]: {

        label: "List Methods",

        icon: <FunctionsIcon fontSize="small" />

    }



};