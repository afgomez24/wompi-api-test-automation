Feature: Creación de transacciones en Wompi

  Scenario: Crear una transacción PSE exitosamente
    Given que el comercio está autenticado en Wompi
    When crea una transacción usando el medio de pago PSE
    Then la transacción debe quedar en estado PENDING

  Scenario: Intentar crear una transacción con token inválido
    Given que el comercio está autenticado con un token inválido
    When crea una transacción usando el medio de pago PSE
    Then la API debe responder con error de autenticación

