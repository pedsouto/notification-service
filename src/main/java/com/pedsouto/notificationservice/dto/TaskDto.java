package com.pedsouto.notificationservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.pedsouto.notificationservice.enums.NotificationStatus;

import java.time.LocalDateTime;

public record TaskDto(String id, String taskName, String description,
                      @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss") LocalDateTime creationDate,
                      @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss") LocalDateTime eventDate,
                      String userEmail,
                      @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss") LocalDateTime updateDate,
                      NotificationStatus notificationStatus) {
}
