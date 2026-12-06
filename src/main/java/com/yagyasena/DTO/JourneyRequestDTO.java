package com.yagyasena.DTO;

import java.time.LocalDateTime;

public class JourneyRequestDTO {
   private String destination;

   private LocalDateTime startTime;

   private LocalDateTime endTime;

   public JourneyRequestDTO() {
   }

   public JourneyRequestDTO(String destination, LocalDateTime startTime, LocalDateTime endTime) {
      this.destination = destination;
      this.startTime = startTime;
      this.endTime = endTime;
   }

   public String getDestination() {
      return destination;
   }

   public void setDestination(String destination) {
      this.destination = destination;
   }

   public LocalDateTime getstartTime() {
      return startTime;
   }

   public void setstartTime(LocalDateTime startTime) {
      this.startTime = startTime;
   }

   public LocalDateTime getendTime() {
      return endTime;
   }

   public void setendTime(LocalDateTime endTime) {
      this.endTime = endTime;
   }

}