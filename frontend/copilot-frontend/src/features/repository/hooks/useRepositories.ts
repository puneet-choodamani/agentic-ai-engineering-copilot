import { useQuery } from "@tanstack/react-query";
import { getRepositories } from "../api/repository";


export function useRepositories(){

return useQuery({
    queryKey:["repositories"],
    queryFn : getRepositories
});


}