package com.devsuperior.dslist.dto;

import com.devsuperior.dslist.entities.Game;


public class GameMinDTO {
    private Long id;
    private String title;
    private Integer year;
    private String imgUrl;
    private String shortDescription;

    public GameMinDTO(){
    }
    public GameMinDTO(Game entity){
        id = entity.getId();
        year = entity.getYear();
        imgUrl = entity.getImgUr();
        shortDescription = entity.getShortDescription();
    }
    public long getId(){
        return id;
    }
    public double getYear(){
        return year;
    }
    public String getImgUrl(){
        return imgUrl;
    }
    public String getShortDescription(){
        return shortDescription;
    }
}
