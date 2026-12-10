package kz.passguard.util;
public final class InputValidator {private InputValidator(){} public static int menuChoice(String input){try{return Integer.parseInt(input.trim());}catch(Exception e){return -1;}}}
