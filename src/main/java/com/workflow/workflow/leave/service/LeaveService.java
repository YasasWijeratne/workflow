package com.workflow.workflow.leave.service;

import com.workflow.workflow.leave.dto.CreateLeaveRequest;
import com.workflow.workflow.leave.dto.LeaveResponse;
import com.workflow.workflow.leave.mapper.LeaveMapper;
import com.workflow.workflow.leave.model.LeaveRequest;
import com.workflow.workflow.leave.repository.LeaveRepository;
import com.workflow.workflow.shared.exception.BadRequestException;
import com.workflow.workflow.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LeaveService {

    private final LeaveRepository leaveRepository;
    private final LeaveMapper leaveMapper;

    @Transactional
    public LeaveResponse applyForLeave(Long employeeId, CreateLeaveRequest request) {
        if (!request.getStartDate().isBefore(request.getEndDate())) {
            throw new BadRequestException("Start date must be before end date");
        }

        if (leaveRepository.existsOverlappingApprovedLeave(employeeId, request.getStartDate(), request.getEndDate())) {
            throw new BadRequestException("Employee already has overlapping approved leave");
        }

        LeaveRequest leave = leaveMapper.toEntity(request);
        leave.setEmployeeId(employeeId);
        leave.setStatus(LeaveRequest.Status.PENDING);

        leave = leaveRepository.save(leave);
        return leaveMapper.toResponse(leave);
    }

    public Page<LeaveResponse> getAllLeaves(Pageable pageable) {
        return leaveRepository.findAll(pageable).map(leaveMapper::toResponse);
    }

    public Page<LeaveResponse> getLeavesByEmployee(Long employeeId, Pageable pageable) {
        return leaveRepository.findByEmployeeId(employeeId, pageable).map(leaveMapper::toResponse);
    }

    public LeaveResponse getLeaveById(Long id) {
        return leaveRepository.findById(id)
                .map(leaveMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id: " + id));
    }

    @Transactional
    public LeaveResponse approveLeave(Long leaveId, Long reviewerId) {
        LeaveRequest leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id: " + leaveId));

        if (leave.getStatus() != LeaveRequest.Status.PENDING) {
            throw new BadRequestException("Only PENDING leave requests can be approved");
        }

        leave.setStatus(LeaveRequest.Status.APPROVED);
        leave.setReviewedBy(reviewerId);
        leave = leaveRepository.save(leave);
        return leaveMapper.toResponse(leave);
    }

    @Transactional
    public LeaveResponse rejectLeave(Long leaveId, Long reviewerId) {
        LeaveRequest leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id: " + leaveId));

        if (leave.getStatus() != LeaveRequest.Status.PENDING) {
            throw new BadRequestException("Only PENDING leave requests can be rejected");
        }

        leave.setStatus(LeaveRequest.Status.REJECTED);
        leave.setReviewedBy(reviewerId);
        leave = leaveRepository.save(leave);
        return leaveMapper.toResponse(leave);
    }

    @Transactional
    public void deleteLeave(Long id) {
        if (!leaveRepository.existsById(id)) {
            throw new ResourceNotFoundException("Leave request not found with id: " + id);
        }
        leaveRepository.deleteById(id);
    }
}
