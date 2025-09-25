package com.sparta.myselectshop.naver.dto;

import org.json.JSONObject;

public record ItemDto(
        String title,
        String link,
        String image,
        int lprice
) {
    public static ItemDto fromJson(JSONObject itemJson) {
        return new ItemDto(
                itemJson.getString("title"),
                itemJson.getString("link"),
                itemJson.getString("image"),
                itemJson.getInt("lprice")
        );
    }
}
