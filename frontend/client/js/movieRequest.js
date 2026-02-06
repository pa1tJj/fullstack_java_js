export class MovieRequest{
    constructor(name, genre, pageNumber, pageSize){
        this.name = name;
        this.genre = genre;
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
    }
}