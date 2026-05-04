package com.banitsmo.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        plugin = {"pretty"},
        features = "src/test/resources/features/proveedores.feature",
        glue = {"com.banitsmo.stepdefinitions"},
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        tags = "@DescargaDocumentosProveedores"
)

public class BanitsmoTest {
}
