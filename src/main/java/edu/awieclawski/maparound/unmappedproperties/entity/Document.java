package edu.awieclawski.maparound.unmappedproperties.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter
public class Document {
    private int id;
    private String title;
    private String text;
    private Date modificationTime;

}