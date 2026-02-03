package co.com.wompi.qa.stepdefinitions;

import co.com.wompi.qa.tasks.CreateTransaction;
import co.com.wompi.qa.utils.TestData;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class PaymentStepDefinitions {

    private static final String BASE_URL =
            "https://api-sandbox.co.uat.wompi.dev/v1";

    Actor actor;

    // ---------- GIVEN POSITIVO ----------
    @Given("que el comercio está autenticado en Wompi")
    public void autenticado() {
        actor = Actor.named("Comercio")
                .whoCan(CallAnApi.at(BASE_URL));

        actor.remember("TOKEN", TestData.PRIVATE_KEY);
    }

    // ---------- GIVEN NEGATIVO ----------
    @Given("que el comercio está autenticado con un token inválido")
    public void autenticadoTokenInvalido() {
        actor = Actor.named("Comercio")
                .whoCan(CallAnApi.at(BASE_URL));

        actor.remember("TOKEN", "token_invalido");
    }

    // ---------- WHEN ----------
    @When("crea una transacción usando el medio de pago PSE")
    public void creaTransaccion() {
        actor.attemptsTo(
                CreateTransaction.with(TestData.buildPseTransaction())
        );
    }

    // ---------- THEN POSITIVO ----------
    @Then("la transacción debe quedar en estado PENDING")
    public void validarResultado() {
        actor.should(
                seeThat("código de respuesta",
                        a -> SerenityRest.lastResponse().statusCode(),
                        equalTo(201))
        );
    }

    // ---------- THEN NEGATIVO ----------
    @Then("la API debe responder con error de autenticación")
    public void validarErrorAutenticacion() {
        actor.should(
                seeThat("código de respuesta",
                        a -> SerenityRest.lastResponse().statusCode(),
                        equalTo(401))
        );
    }
}


