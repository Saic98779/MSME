package com.metaverse.msme.mongo.controller;

import com.metaverse.msme.mongo.document.EnterpriseMaster;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnterpriseMasterDynamicFilterResponse {
    private List<EnterpriseMaster> content;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;
}

