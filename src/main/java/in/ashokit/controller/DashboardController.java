package in.ashokit.controller;

import in.ashokit.dto.DashboardResponseDTO;
import in.ashokit.service.DashboardService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping
    public ResponseEntity<DashboardResponseDTO> getDashboardData() {

        DashboardResponseDTO response =
                dashboardService.getDashboardData();

        return ResponseEntity.ok(response);
    }
}