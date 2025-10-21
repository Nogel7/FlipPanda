package com.ict.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.NoHandlerFoundException;

/**
 * Global Exception Handler for the application
 * Handles all uncaught exceptions in a centralized manner
 */
@ControllerAdvice
public class GlobalExceptionHandler {

	private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	/**
	 * Handle 404 - Not Found errors
	 */
	@ExceptionHandler(NoHandlerFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ModelAndView handleNotFound(NoHandlerFoundException ex) {
		logger.error("404 Error: {}", ex.getMessage());

		ModelAndView mav = new ModelAndView();
		mav.addObject("exception", ex);
		mav.addObject("errorMessage", "Requested page not found");
		mav.setViewName("error/404");
		return mav;
	}

	/**
	 * Handle all other exceptions
	 */
	@ExceptionHandler(Exception.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public ModelAndView handleException(Exception ex) {
		logger.error("Unexpected error occurred", ex);

		ModelAndView mav = new ModelAndView();
		mav.addObject("exception", ex);
		mav.addObject("errorMessage", "An unexpected error occurred");
		mav.setViewName("error/error");
		return mav;
	}

	/**
	 * Handle IllegalArgumentException
	 */
	@ExceptionHandler(IllegalArgumentException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ModelAndView handleIllegalArgument(IllegalArgumentException ex) {
		logger.warn("Invalid argument: {}", ex.getMessage());

		ModelAndView mav = new ModelAndView();
		mav.addObject("exception", ex);
		mav.addObject("errorMessage", "Invalid request parameters");
		mav.setViewName("error/400");
		return mav;
	}
}
