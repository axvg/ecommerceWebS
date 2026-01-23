package com.cakefactory.commerce;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;


import org.htmlunit.WebClient;
import org.htmlunit.html.HtmlListItem;
import org.htmlunit.html.HtmlPage;
import org.htmlunit.html.HtmlUnorderedList;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

@WebMvcTest(CatalogController.class)
class CommerceApplicationTests {

	@Autowired
	private WebClient webClient;

	@Test
	void contextLoads() {
	}

	@Test
	@DisplayName("catalog has 4 items")
	void testCatalogContent() throws Exception {
		HtmlPage page = webClient.getPage("http://localhost/");
		System.out.println("<<<<LOGS>>>>>");
		System.out.println(page.getBody());
		System.out.println("<<<<LOGS>>>>>");

		List<HtmlListItem> items = page.getByXPath("//ul/li");

		assertThat(items).hasSize(4);
	}
}
