
import {   useMutation , useQueryClient  } from "@tanstack/react-query";

import { deleteRepository } from "../api/repository";
export function useDeleteRepository() {

    const queryClient = useQueryClient();

    return useMutation({

        mutationFn: deleteRepository,

        onSuccess: () => {

            queryClient.invalidateQueries({
                queryKey: ["repositories"]
            });

        }

    });

}