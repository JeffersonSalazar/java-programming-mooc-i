/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jefferson
 */
public class Book {
    private String title;
    private int numberOfPages;
    private int publicationYear;
    
    public Book (String newTitle, int newNumberOfPages, int newpublicationYear){
    this.title = newTitle;
    this.numberOfPages = newNumberOfPages;
    this.publicationYear = newpublicationYear;
    }
    
    public String title (){
        return this.title;
    }
    
    public String numberOfPages(){
        return this.numberOfPages + " pages";
    }
    
    public int publicationYear(){
       return publicationYear;
    }
    
    public String everything (){
        return this.title + ", " + this.numberOfPages + " pages, " + this.publicationYear;
    }
    
    
}
