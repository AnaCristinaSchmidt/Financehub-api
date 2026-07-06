package com.financehub.api.controller;

import com.financehub.api.dto.CategoryRequest;
import com.financehub.api.dto.CategoryResponse;
import com.financehub.api.enums.CategoryType;
import com.financehub.api.security.UserPrincipal;
import com.financehub.api.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public List<CategoryResponse> list(@AuthenticationPrincipal UserPrincipal principal,
                                       @RequestParam(required = false) CategoryType type) {
        return categoryService.list(principal.user(), type);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse create(@AuthenticationPrincipal UserPrincipal principal, @Valid @RequestBody CategoryRequest request) {
        return categoryService.create(principal.user(), request);
    }

    @PutMapping("/{id}")
    public CategoryResponse update(@AuthenticationPrincipal UserPrincipal principal, @PathVariable Long id, @Valid @RequestBody CategoryRequest request) {
        return categoryService.update(principal.user(), id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@AuthenticationPrincipal UserPrincipal principal, @PathVariable Long id) {
        categoryService.delete(principal.user(), id);
    }
}
