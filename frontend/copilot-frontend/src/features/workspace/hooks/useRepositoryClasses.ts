import { useQuery } from "@tanstack/react-query";

import { getRepositoryClasses } from "../api/repositoryExplorerApi";

export function useRepositoryClasses(repositoryId: string) {

    return useQuery({

        queryKey: ["repositoryClasses", repositoryId],

        queryFn: () => getRepositoryClasses(repositoryId),

        enabled: !!repositoryId

    });

}