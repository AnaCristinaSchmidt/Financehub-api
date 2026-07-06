package com.financehub.api.service;

import com.financehub.api.dto.GoalRequest;
import com.financehub.api.entity.Goal;
import com.financehub.api.entity.User;
import com.financehub.api.repository.GoalRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GoalServiceTest {

    @Mock
    private GoalRepository goalRepository;

    @InjectMocks
    private GoalService goalService;

    @Test
    void shouldMarkGoalAsAchievedWhenCurrentAmountReachesTarget() {
        var user = User.builder().id(1L).build();
        var request = new GoalRequest("Comprar carro", BigDecimal.valueOf(40000), BigDecimal.valueOf(40000), null);
        when(goalRepository.save(any(Goal.class))).thenAnswer(invocation -> {
            Goal goal = invocation.getArgument(0);
            goal.setId(7L);
            return goal;
        });

        var response = goalService.create(user, request);

        assertThat(response.achieved()).isTrue();
        assertThat(response.progressPercent()).isEqualByComparingTo("100.00");
    }
}
