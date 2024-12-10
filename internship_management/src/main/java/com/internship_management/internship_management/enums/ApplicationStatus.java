package com.internship_management.internship_management.enums;

public enum ApplicationStatus {
    RECEIVED,       //visible to both student and supervisor after the student has handed in their application
    IN_PROGRESS,    //in process, only visible for student, only possible after application has been flagged
    ACCEPTED,       //visible to both student and supervisor after the supervisor has accepted the application with the click of a button
    DECLINED,       //visible to both student and supervisor after the supervisor has rejected the application with the click of a button
    FLAGGED,        //visible to both student and supervisor after the supervisor has sent back comments and clicked a button to flag the application
    DELETED         //visible to both student and supervisor after the student has deleted their application
}
