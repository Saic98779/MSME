package com.metaverse.msme.mongo.controller;

import com.metaverse.msme.common.ApplicationAPIResponse;
import com.metaverse.msme.mongo.document.MongoCustomerNote;
import com.metaverse.msme.mongo.service.MongoCustomerNoteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mongo/customer-notes")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:4200"})
@Tag(name = "Mongo Customer Notes", description = "MongoDB-backed sample APIs")
@ConditionalOnProperty(prefix = "app.mongo", name = "enabled", havingValue = "true")
public class MongoCustomerNoteController {

    private final MongoCustomerNoteService service;

    public MongoCustomerNoteController(MongoCustomerNoteService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Create a Mongo customer note")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Note created",
                    content = @Content(schema = @Schema(implementation = ApplicationAPIResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request",
                    content = @Content(schema = @Schema(implementation = ApplicationAPIResponse.class)))
    })
    public ResponseEntity<ApplicationAPIResponse<MongoCustomerNote>> create(@RequestBody MongoCustomerNote request) {
        try {
            MongoCustomerNote saved = service.create(request);
            ApplicationAPIResponse<MongoCustomerNote> response = ApplicationAPIResponse.<MongoCustomerNote>builder()
                    .data(saved)
                    .success(true)
                    .message("Note created successfully")
                    .code(HttpStatus.CREATED.value())
                    .build();
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            ApplicationAPIResponse<MongoCustomerNote> response = ApplicationAPIResponse.<MongoCustomerNote>builder()
                    .success(false)
                    .message(e.getMessage())
                    .code(HttpStatus.BAD_REQUEST.value())
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @GetMapping
    @Operation(summary = "List Mongo customer notes by referenceId")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Notes fetched",
                    content = @Content(schema = @Schema(implementation = ApplicationAPIResponse.class))),
            @ApiResponse(responseCode = "400", description = "Missing referenceId",
                    content = @Content(schema = @Schema(implementation = ApplicationAPIResponse.class)))
    })
    public ResponseEntity<ApplicationAPIResponse<List<MongoCustomerNote>>> list(@RequestParam String referenceId) {
        try {
            List<MongoCustomerNote> notes = service.findByReferenceId(referenceId);
            ApplicationAPIResponse<List<MongoCustomerNote>> response = ApplicationAPIResponse.<List<MongoCustomerNote>>builder()
                    .data(notes)
                    .success(true)
                    .message("Notes fetched successfully")
                    .code(HttpStatus.OK.value())
                    .build();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApplicationAPIResponse<List<MongoCustomerNote>> response = ApplicationAPIResponse.<List<MongoCustomerNote>>builder()
                    .success(false)
                    .message(e.getMessage())
                    .code(HttpStatus.BAD_REQUEST.value())
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @GetMapping("/latest")
    @Operation(summary = "Get latest note for a referenceId")
    public ResponseEntity<ApplicationAPIResponse<Object>> latest(@RequestParam String referenceId) {
        try {
            return service.getLatest(referenceId)
                    .<ResponseEntity<ApplicationAPIResponse<Object>>>map(note -> {
                        ApplicationAPIResponse<Object> response = ApplicationAPIResponse.builder()
                                .data(note)
                                .success(true)
                                .message("Latest note fetched successfully")
                                .code(HttpStatus.OK.value())
                                .build();
                        return ResponseEntity.ok(response);
                    })
                    .orElseGet(() -> {
                        ApplicationAPIResponse<Object> response = ApplicationAPIResponse.builder()
                                .success(false)
                                .message("No note found for referenceId")
                                .code(HttpStatus.NOT_FOUND.value())
                                .build();
                        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                    });
        } catch (Exception e) {
            ApplicationAPIResponse<Object> response = ApplicationAPIResponse.builder()
                    .success(false)
                    .message(e.getMessage())
                    .code(HttpStatus.BAD_REQUEST.value())
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @GetMapping("/ping")
    public ResponseEntity<ApplicationAPIResponse<Map<String, String>>> ping() {
        ApplicationAPIResponse<Map<String, String>> response = ApplicationAPIResponse.<Map<String, String>>builder()
                .data(Map.of("status", "ok", "store", "mongodb"))
                .success(true)
                .message("MongoDB API is running")
                .code(HttpStatus.OK.value())
                .build();
        return ResponseEntity.ok(response);
    }
}
