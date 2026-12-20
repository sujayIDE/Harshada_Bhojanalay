package in.ashokit.service;

import in.ashokit.dto.DashboardResponseDTO;
import in.ashokit.enums.OrderStatus;
import in.ashokit.enums.SubscriptionStatus;
import in.ashokit.repository.DashboardRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class DashboardService {

    @Autowired
    private DashboardRepository dashboardRepository;

    public DashboardResponseDTO getDashboardData() {

        // Get today's start and end time
        LocalDate today = LocalDate.now();

        LocalDateTime startDate = today.atStartOfDay();
        LocalDateTime endDate = today.atTime(LocalTime.MAX);

        // Get dashboard statistics
        Long totalCustomers =
                dashboardRepository.getTotalCustomers();

        Long activeSubscriptions =
                dashboardRepository.getActiveSubscriptions(
                        SubscriptionStatus.ACTIVE
                );

        Long todayOrders =
                dashboardRepository.getTodayOrders(
                        startDate, endDate
                );

        Long pendingOrders =
                dashboardRepository.getPendingOrders(
                        OrderStatus.DELIVERED,
                        OrderStatus.CANCELLED
                );

        Long deliveredOrders =
                dashboardRepository.getDeliveredOrders(
                        OrderStatus.DELIVERED
                );

        var todayRevenue =
                dashboardRepository.getTodayRevenue(
                        startDate,
                        endDate,
                        OrderStatus.DELIVERED
                );

        return new DashboardResponseDTO(
                totalCustomers,
                activeSubscriptions,
                todayOrders,
                pendingOrders,
                deliveredOrders,
                todayRevenue
        );
    }
}