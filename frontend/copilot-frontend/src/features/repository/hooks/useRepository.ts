import { useQuery } from "@tanstack/react-query";
import { getRepository } from "../api/repository";

export function useRepository(repositoryId: string) {

    return useQuery({

        queryKey: ["repository", repositoryId],

        queryFn: () => getRepository(repositoryId),

        enabled: !!repositoryId

    });

}