export interface Repository {

    id: string;

    repositoryName: string;

    status: string;

    fileCount: number;

    segmentCount: number;

    indexedAt?: string;

}