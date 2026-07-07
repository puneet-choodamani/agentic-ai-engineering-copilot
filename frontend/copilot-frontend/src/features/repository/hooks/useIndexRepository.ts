import { useMutation, useQuery, useQueryClient } from "@tanstack/react-query";

import { indexRepository } from "../api/repository";

export function useIndexRepository(){

    const queryClient= useQueryClient();

    return useMutation({
        mutationFn : indexRepository,

        onSuccess :() =>{
            queryClient.invalidateQueries({
                queryKey: ["repositories"]
            });
        }
    });
}

