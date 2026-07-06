package com.financehub.api.service;

import com.financehub.api.dto.GoalRequest;
import com.financehub.api.dto.GoalResponse;
import com.financehub.api.entity.Goal;
import com.financehub.api.entity.User;
import com.financehub.api.exception.ResourceNotFoundException;
import com.financehub.api.mapper.FinanceMapper;
import com.financehub.api.repository.GoalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GoalService {

    private final GoalRepository goalRepository;

    public List<GoalResponse> list(User user) {
        return goalRepository.findByUserId(user.getId()).stream().map(FinanceMapper::toResponse).toList();
    }

    @Transactional
    public GoalResponse create(User user, GoalRequest request) {
        var goal = Goal.builder()
                .user(user)
                .name(request.name())
                .targetAmount(request.targetAmount())
                .currentAmount(request.currentAmount())
                .deadline(request.deadline())
                .achieved(request.currentAmount().compareTo(request.targetAmount()) >= 0)
                .build();
        return FinanceMapper.toResponse(goalRepository.save(goal));
    }

    @Transactional
    public GoalResponse update(User user, Long id, GoalRequest request) {
        var goal = goalRepository.findByIdAndUserId(id, user.getId()).orElseThrow(() -> new ResourceNotFoundException("Goal", id));
        goal.setName(request.name());
        goal.setTargetAmount(request.targetAmount());
        goal.setCurrentAmount(request.currentAmount());
        goal.setDeadline(request.deadline());
        goal.setAchieved(request.currentAmount().compareTo(request.targetAmount()) >= 0);
        return FinanceMapper.toResponse(goalRepository.save(goal));
    }

    @Transactional
    public void delete(User user, Long id) {
        var goal = goalRepository.findByIdAndUserId(id, user.getId()).orElseThrow(() -> new ResourceNotFoundException("Goal", id));
        goalRepository.delete(goal);
    }
}
