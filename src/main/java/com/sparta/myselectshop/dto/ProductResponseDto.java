package com.sparta.myselectshop.dto;

import com.sparta.myselectshop.entity.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public record ProductResponseDto(
        Long id,
        String title,
        String link,
        String image,
        int lprice,
        int myprice,
        List<FolderResponseDto> productFolderList
) {

    public static ProductResponseDto from(Product product) {
        return new ProductResponseDto(
                product.getId(),
                product.getTitle(),
                product.getLink(),
                product.getImage(),
                product.getLprice(),
                product.getMyprice(),
                product.getProductFolderList().stream()
                        .map(pf -> FolderResponseDto.from(pf.getFolder()))
                        .toList()
        );
    }
}
