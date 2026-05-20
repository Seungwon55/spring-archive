package com.hello.board.dto.request;

import lombok.Getter;
import lombok.ToString;

@Getter @ToString
public class SearchCondition {

    private final String option;
    private final String keyword;
    private final Integer page;
    private final boolean hasSearch;

    public SearchCondition(String option, String keyword, Integer page) {
        this.option = option;
        this.keyword = keyword;
        this.page = page == null ? 1 : page;
        this.hasSearch = option != null && !option.isBlank()
                && keyword != null && !keyword.isBlank();
    }
}