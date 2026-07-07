import { useMutation, useQueryClient} from "@tanstack/react-query";
import { uploadRepository } from "../api/repository";



export function useUploadRepository(){

     const queryClient = useQueryClient();
 
     return useMutation({
 
         mutationFn: uploadRepository,
 
         onSuccess: () => {
 
             queryClient.invalidateQueries({
                 queryKey: ["repositories"]
             });
 
         }
 
     });
}


