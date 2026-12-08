package com.dhiraj.drivemate.notice;

public record DriveDetails(
        String company,
        String role,
        Double packageLpa,
        Double minCgpa,
        Integer maxBacklogs,
        String lastDate,
        String location,
        String bondDetails
) {}