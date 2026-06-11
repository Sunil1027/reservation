package com.example.demo;

import java.time.LocalTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.example.demo.repository.ReservationRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@Controller

public class ReservationController {
	 
	@Autowired
	ReservationRepository repository;

	@RequestMapping(value = "/login", method = RequestMethod.GET)
	public ModelAndView login(ModelAndView mav) {

	    mav.setViewName("login");
	    return mav;
	}


	@RequestMapping(value = "/reservation", method = RequestMethod.GET)
	public ModelAndView index(
			@ModelAttribute("formModel") Reservation reservation,
			 BindingResult result,
			ModelAndView mav) {

		mav.setViewName("index");
		mav.addObject("title", "予約管理");
		mav.addObject("msg", "予約情報を入力してください。");
		
		Iterable<Reservation> list = repository.findAll();
		mav.addObject("data", list);

		return mav;
	}
	@RequestMapping(value = "/reservation", method = RequestMethod.POST)
	public ModelAndView form(
			@Valid @ModelAttribute("formModel") Reservation reservation,
	        BindingResult result,
	        ModelAndView mav) {

	    LocalTime time = reservation.getReservationTime();

	    LocalTime startTime = reservation.getReservationTime();

	    if (startTime != null && reservation.getReservationHours() != null) {

	        LocalTime endTime =
	                startTime.plusHours(reservation.getReservationHours());

	        mav.addObject("endTime", endTime);

	        // 閉店時間チェック
	        if (endTime.isAfter(LocalTime.of(20, 0))) {
	            result.rejectValue(
	                    "reservationHours",
	                    "",
	                    "営業時間内に終了する時間を選択してください");
	        }
	    }
	    if (startTime != null) {

	        if (startTime.isBefore(LocalTime.of(10, 0))
	                || startTime.isAfter(LocalTime.of(20, 0))) {

	            result.rejectValue(
	                    "reservationTime",
	                    "",
	                    "営業時間は10:00～20:00です");
	        }

	        if (!startTime.isBefore(LocalTime.of(15, 0))
	                && startTime.isBefore(LocalTime.of(16, 0))) {

	            result.rejectValue(
	                    "reservationTime",
	                    "",
	                    "15:00～16:00は休憩時間です");
	        }
	    }
	    if (result.hasErrors()) {

	        mav.setViewName("index");
	        mav.addObject("title", "予約管理");
	        mav.addObject("msg", "入力内容を確認してください");
	        mav.addObject("data", repository.findAll());

	        return mav;
	    }

	    repository.saveAndFlush(reservation);

	    return new ModelAndView("redirect:/reservation");
	}

	@RequestMapping(value = "/edit/{id}", method = RequestMethod.GET)
	public ModelAndView edit(
			@ModelAttribute Reservation reservation,
			@PathVariable int id,
			ModelAndView mav) {

		mav.setViewName("edit");
		mav.addObject("title", "予約編集");

		Optional<Reservation> data =
				repository.findById((long) id);

		mav.addObject("formModel", data.get());

		return mav;
	}

	@RequestMapping(value = "/edit", method = RequestMethod.POST)
	@Transactional
	public ModelAndView update(
			@ModelAttribute Reservation reservation,
			ModelAndView mav) {

		repository.saveAndFlush(reservation);
		return new ModelAndView("redirect:/reservation");
	}

	@RequestMapping(value = "/delete/{id}", method = RequestMethod.GET)
	public ModelAndView delete(
			@PathVariable int id,
			ModelAndView mav) {

		mav.setViewName("delete");
		mav.addObject("title", "予約削除");
		mav.addObject("msg", "削除してもよろしいですか？");

		Optional<Reservation> data =
				repository.findById((long) id);

		mav.addObject("formModel", data.get());

		return mav;
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	@Transactional
	public ModelAndView remove(
			@RequestParam long id,
			ModelAndView mav) {

		repository.deleteById(id);
		return new ModelAndView("redirect:/reservation");
	}
}