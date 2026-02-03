package co.com.wompi.qa.tasks;

import co.com.wompi.qa.models.TransactionRequest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class CreateTransaction implements Task {

    private final TransactionRequest request;

    public CreateTransaction(TransactionRequest request) {
        this.request = request;
    }

    public static CreateTransaction with(TransactionRequest request) {
        return instrumented(CreateTransaction.class, request);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String token = actor.recall("TOKEN");

        actor.attemptsTo(
                Post.to("/transactions")
                        .with(req -> req
                                .header("Authorization", "Bearer " + token)
                                .contentType("application/json")
                                .body(request)
                        )
        );
    }
}


