package com.shztrk.shazamtrk.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class ShazamRequest {
    private String trackTitle;
    private String artist;
}
