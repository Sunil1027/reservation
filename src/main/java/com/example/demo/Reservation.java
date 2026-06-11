package com.example.demo;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name="Reservation")
public class Reservation {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @NotBlank(message = "予約者名を入力してください")
	    @Pattern(
	        regexp = "^[A-Za-zァ-ヶー　 ]+$",
	        message = "英字またはカタカナで入力してください")
	    private String customerName;

	    @NotBlank(message = "電話番号を入力してください")
	    @Pattern(
	        regexp = "^\\d{2,4}-\\d{2,4}-\\d{3,4}$",
	        message = "090-1234-5678形式で入力してください")
	    private String phoneNumber;

	    public Integer getReservationHours() {
			return reservationHours;
		}

		public void setReservationHours(Integer reservationHours) {
			this.reservationHours = reservationHours;
		}
		@DateTimeFormat(pattern = "yyyy-MM-dd")
		@FutureOrPresent(message = "本日以降の日付を入力してください")
	    @NotNull(message = "予約日を入力してください")
	    private LocalDate reservationDate;
	    
		@NotNull(message = "利用時間を選択してください")
		@Min(value = 1, message = "1時間以上を入力してください")
		private Integer reservationHours;

	    @DateTimeFormat(pattern = "HH:mm")
	    @NotNull(message = "予約時間を入力してください")
	    private LocalTime reservationTime;
	    
	    @NotNull(message = "人数を入力してください")
	    @Min(value = 1, message = "人数は1人以上入力してください")
	    private Integer numberOfPeople;
	    
	  
		public Reservation() {
		}

		  // 終了時間を自動計算
	    public LocalTime getEndTime() {
	        if (reservationTime != null && reservationHours != null) {
	            return reservationTime.plusHours(reservationHours);
	        }
	        return null;
	    }
		public Long getId() {
			return id;
			

		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getCustomerName() {
			return customerName;
		}
		public void setCustomerName(String customerName) {
			this.customerName = customerName;
		}
		public String getPhoneNumber() {
			return phoneNumber;
		}
		public void setPhoneNumber(String phoneNumber) {
			this.phoneNumber = phoneNumber;
		}
		public LocalDate getReservationDate() {
			return reservationDate;
		}
		public void setReservationDate(LocalDate reservationDate) {
			this.reservationDate = reservationDate;
		}
		public LocalTime getReservationTime() {
			return reservationTime;
		}
		public void setReservationTime(LocalTime reservationTime) {
			this.reservationTime = reservationTime;
		}
		public Integer getNumberOfPeople() {
			return numberOfPeople;
		}
		public void setNumberOfPeople(Integer numberOfPeople) {
			this.numberOfPeople = numberOfPeople;
		}
	    
}
