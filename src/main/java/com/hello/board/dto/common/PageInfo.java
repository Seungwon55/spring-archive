package com.hello.board.dto.common;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.domain.Page;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@JsonPropertyOrder({"totalCnt", "totalPage", "pageSize", "page", "hasPrevious", "hasNext"})
public class PageInfo {

    private int totalCnt;
    private int totalPage;
    private int pageSize;
    private int page;
    private boolean hasPrevious;
    private boolean hasNext;

    public static PageInfo from(Page<?> pagedData) {
        return new PageInfo(
                (int) pagedData.getTotalElements(),
                pagedData.getTotalPages(),
                pagedData.getSize(),
                pagedData.getNumber() + 1,
                pagedData.hasPrevious(),
                pagedData.hasNext()
        );
    }
}
