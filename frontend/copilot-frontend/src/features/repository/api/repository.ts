


import type { Repository } from "../types/Repository";

import client from "../../../api/client";
import type { UploadResponse } from "../types/UploadResponse";



export async function getRepositories():Promise<Repository[]> {

    const response = await client.get("/repositories");

    return response.data;
}

export async function deleteRepository(id : string){

    await client.delete(`/repositories/${id}`);

}

export async function uploadRepository (file : File): Promise<UploadResponse> {

    const formData = new FormData();

    formData.append("file" , file);
     const repsone =await client.post(`/repositories/upload`,
        formData,{
            headers : {
                "Content-Type" : "multipart/from-data"
            },

        }
     );

     return repsone.data;
}

export async function indexRepository(repositoryId: string){
    return client.post(`/repositories/${repositoryId}/index`);

}

export async function getRepository(
    repositoryId: string
): Promise<Repository> {

    const response = await client.get(
        `/repositories/${repositoryId}/status`
    );

    return response.data;

}