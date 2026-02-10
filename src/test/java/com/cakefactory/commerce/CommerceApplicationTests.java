package com.cakefactory.commerce;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.htmlunit.MockMvcWebClientBuilder;

import com.cakefactory.commerce.catalog.CatalogController;
import com.cakefactory.commerce.catalog.CatalogService;
import com.cakefactory.commerce.catalog.Item;

import org.htmlunit.WebClient;
import org.htmlunit.html.HtmlListItem;
import org.htmlunit.html.HtmlPage;
import org.htmlunit.html.HtmlUnorderedList;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;

@WebMvcTest(CatalogController.class)
class CommerceApplicationTests {

	private WebClient webClient;

	@Autowired
	MockMvc mockMvc;

	@MockBean
	CatalogService catalogService;

	@BeforeEach
	void setUp() {
		this.webClient = MockMvcWebClientBuilder.mockMvcSetup(mockMvc).build();

		when(catalogService.getItems()).thenReturn(List.of(
			new Item("A", BigDecimal.ONE),
			new Item("B", BigDecimal.ONE),
			new Item("C", BigDecimal.ONE),
			new Item("D", BigDecimal.ONE)
		));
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
