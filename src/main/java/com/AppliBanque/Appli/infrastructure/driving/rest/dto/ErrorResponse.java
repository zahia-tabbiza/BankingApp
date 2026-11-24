package com.AppliBanque.Appli.infrastructure.driving.rest.dto;

import java.time.Instant;

public record ErrorResponse(
                            String error,
                            String message,
                            Instant timeStamp ) {
}
