package com.masti.commons.dtos;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProjectDto {
    private Long id;
    private String name;
    private String shortName;

    @Builder.Default
    private Boolean isActive = Boolean.TRUE;
}
