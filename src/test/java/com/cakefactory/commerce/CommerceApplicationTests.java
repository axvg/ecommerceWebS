package com.cakefactory.commerce;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;


import org.htmlunit.WebClient;
import org.htmlunit.html.HtmlPage;

import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

@WebMvcTest(CatalogController.class)
class CommerceApplicationTests {

	@Autowired
	private WebClient webClient;

	@Test
	void contextLoads() {
	}

	@Test
	void testCatalogContent() throws Exception {
		HtmlPage page = webClient.getPage("/index");
		// System.out.println("<<<<LOGS>>>>>");
		// System.out.println(page.getBody());
		// System.out.println("<<<<LOGS>>>>>");
		// assertThat(page.getTitleText()).isEqualTo("foobar");
	}
}
