package com.financehub.api.service;

import com.financehub.api.dto.CategoryRequest;
import com.financehub.api.dto.CategoryResponse;
import com.financehub.api.entity.Category;
import com.financehub.api.entity.User;
import com.financehub.api.enums.CategoryType;
import com.financehub.api.exception.ResourceNotFoundException;
import com.financehub.api.mapper.FinanceMapper;
import com.financehub.api.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<CategoryResponse> list(User user, CategoryType type) {
        var categories = type == null
                ? categoryRepository.findByUserIdAndActiveTrue(user.getId())
                : categoryRepository.findByUserIdAndTypeAndActiveTrue(user.getId(), type);
        return categories.stream().map(FinanceMapper::toResponse).toList();
    }

    public Category getOwned(Long id, User user) {
        return categoryRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Category", id));
    }

    @Transactional
    public CategoryResponse create(User user, CategoryRequest request) {
        var category = Category.builder()
                .user(user)
                .name(request.name())
                .type(request.type())
                .color(request.color())
                .active(true)
                .build();
        return FinanceMapper.toResponse(categoryRepository.save(category));
    }

    @Transactional
    public CategoryResponse update(User user, Long id, CategoryRequest request) {
        var category = getOwned(id, user);
        category.setName(request.name());
        category.setType(request.type());
        category.setColor(request.color());
        return FinanceMapper.toResponse(categoryRepository.save(category));
    }

    @Transactional
    public void delete(User user, Long id) {
        var category = getOwned(id, user);
        category.setActive(false);
        categoryRepository.save(category);
    }
}
