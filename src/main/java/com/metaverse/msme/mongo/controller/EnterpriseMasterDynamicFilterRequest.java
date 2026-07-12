package com.metaverse.msme.mongo.controller;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EnterpriseMasterDynamicFilterRequest {
    private Map<String, Object> filters;
    private Integer page;
    private Integer size;
}

