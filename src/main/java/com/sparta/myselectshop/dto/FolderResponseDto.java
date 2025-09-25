package com.sparta.myselectshop.dto;

import com.sparta.myselectshop.entity.Folder;

public record FolderResponseDto(
        Long id,
        String name
) {
    public static FolderResponseDto from(Folder folder) {
        return new FolderResponseDto(
                folder.getId(),
                folder.getName()
        );
    }
}
