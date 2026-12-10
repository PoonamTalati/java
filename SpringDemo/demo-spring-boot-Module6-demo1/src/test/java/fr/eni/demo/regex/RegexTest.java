package fr.eni.demo.regex;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.jupiter.api.Test;

public class RegexTest {

	@Test
	public void test_contient1chiffre() {
		String dataOK = "3";
		String dataOK2 = "B4G5";
		String dataKO = "Bonjour";

		String regex = "\\d";

		Pattern pattern = Pattern.compile(regex);
		Matcher matcherOK = pattern.matcher(dataOK);
		Matcher matcherOK2 = pattern.matcher(dataOK2);
		Matcher matcherKO = pattern.matcher(dataKO);

		assertTrue(matcherOK.find());
		assertTrue(matcherOK2.find());
		assertFalse(matcherKO.find());
	}

	@Test
	public void test_commenceParHello() {
		String dataOK = "Hello World";
		String dataOK2 = "Hello_World";
		String dataKO = "Bonjour et Hello";

		String regex = "^Hello";

		Pattern pattern = Pattern.compile(regex);
		Matcher matcherOK = pattern.matcher(dataOK);
		Matcher matcherOK2 = pattern.matcher(dataOK2);
		Matcher matcherKO = pattern.matcher(dataKO);

		assertTrue(matcherOK.find());
		assertTrue(matcherOK2.find());
		assertFalse(matcherKO.find());
	}

	@Test
	public void test_terminerPar_fr() {
		String dataOK = "titi@campus-eni.fr";
		String dataKO = "titi@campus-eni.com";

		String regex = "fr$";

		Pattern pattern = Pattern.compile(regex);
		Matcher matcherOK = pattern.matcher(dataOK);
		Matcher matcherKO = pattern.matcher(dataKO);

		assertTrue(matcherOK.find());
		assertFalse(matcherKO.find());
	}

	@Test
	public void test_regex_email() {
		String dataOK = "abaille@campus-eni.fr";
		String dataOK2 = "abaille@eni.com";
		String dataKO = "toto@truc";
		String dataKO2 = "toto2@truc.fr";

		String regex = "^([a-z]+)@[a-z-]+(\\.[a-z]{2,})$";

		Pattern pattern = Pattern.compile(regex);
		Matcher matcherOK = pattern.matcher(dataOK);
		Matcher matcherOK2 = pattern.matcher(dataOK2);
		Matcher matcherKO = pattern.matcher(dataKO);
		Matcher matcherKO2 = pattern.matcher(dataKO2);

		assertTrue(matcherOK.find());
		assertTrue(matcherOK2.find());
		assertFalse(matcherKO.find());
		assertFalse(matcherKO2.find());
	}

	// Commence par Bonjour A
	// Suivi d'au moin 1 l
	@Test
	public void test_commence_par() {
		String dataOK = "Bonjour Anna Alexa";
		String dataOK2 = "Bonjour Anne-Lise et Philippe";

		String dataKO = "Bonjour à Narbonne";
		String dataKO2 = "Bonjour Anne-Lise et Fred";

		String regex = "^Bonjour A.+?l";

		Pattern pattern = Pattern.compile(regex);
		Matcher matcherOK = pattern.matcher(dataOK);
		Matcher matcherOK2 = pattern.matcher(dataOK2);
		Matcher matcherKO = pattern.matcher(dataKO);
		Matcher matcherKO2 = pattern.matcher(dataKO2);

		assertTrue(matcherOK.find());
		assertTrue(matcherOK2.find());
		assertFalse(matcherKO.find());
		assertFalse(matcherKO2.find());
	}

	// Gestion monnaie en Euro
	// Un nombre suivi €
	// Il peut avoir 2 décimales (avec une virgule)
	// Tout autre cas n'est pas autorisé
	@Test
	public void test_monnaie_euro() {
		String dataOK = "1543,45€";
		String dataOK2 = "1342€";

		String dataKO = "154,1€";
		String dataKO2 = "1543,90$";

		String regex = "^[0-9]+\\d*(\\,\\d{2})?€$";

		Pattern pattern = Pattern.compile(regex);
		Matcher matcherOK = pattern.matcher(dataOK);
		Matcher matcherOK2 = pattern.matcher(dataOK2);
		Matcher matcherKO = pattern.matcher(dataKO);
		Matcher matcherKO2 = pattern.matcher(dataKO2);

		assertTrue(matcherOK.find());
		assertTrue(matcherOK2.find());
		assertFalse(matcherKO.find());
		assertFalse(matcherKO2.find());
	}

}