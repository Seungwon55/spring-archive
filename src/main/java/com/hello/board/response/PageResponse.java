package com.hello.board.response;

import com.hello.board.dto.common.PageInfo;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.domain.Page;

import java.util.List;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class PageResponse<T> {

    private List<T> content;
    private PageInfo pageInfo;

    public static <T> PageResponse<T> getPageResponse(Page<T> pagedData) {
        return new PageResponse<>(pagedData.getContent(), PageInfo.from(pagedData));
    }
}
