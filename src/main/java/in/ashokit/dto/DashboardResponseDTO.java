
package in.ashokit.dto;

import java.math.BigDecimal;

public record DashboardResponseDTO(

        Long totalCustomers,

        Long activeSubscriptions,

        Long todayOrders,

        Long pendingOrders,

        Long deliveredOrders,

        BigDecimal todayRevenue

) {
}
