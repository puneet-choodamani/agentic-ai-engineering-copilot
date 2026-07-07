import axios from "axios";

export interface RepositoryClass {

    className: string;

    packageName: string;

    type: string;

}

export async function getRepositoryClasses(repositoryId: string) {

    const response = await axios.get<RepositoryClass[]>(

        `http://localhost:8080/api/repositories/${repositoryId}/classes`

    );

    return response.data;

}