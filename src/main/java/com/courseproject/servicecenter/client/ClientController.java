package com.courseproject.servicecenter.client;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {
    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public ResponseEntity<List <Client>> getAllClients () {
        return new ResponseEntity<>(clientService.getAllClients(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> createClient (@RequestBody Client client) {
        this.clientService.createClient(client);

        return new ResponseEntity<>("Client successfully created!", HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Client> getClientById (@PathVariable Long id) {
        Client client = clientService.getClientById(id);

        if (client == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(client, HttpStatus.OK);
    }


    @PutMapping ("/{id}")
    public ResponseEntity<String>  updateClient (@PathVariable Long id, @RequestBody Client updatedClient) {
        boolean updated = clientService.updateClient(id, updatedClient);
        if (updated) {
            return  ResponseEntity.ok("Client was updated");
        }
        return new ResponseEntity<>("Client was not updated", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<String> deleteClient (@PathVariable Long id) {
        boolean isDeleted = clientService.deleteClient(id);
        if(isDeleted) {
            return ResponseEntity.ok("Client was deleted");
        }
        return new ResponseEntity<>("Client was not deleted", HttpStatus.NOT_FOUND);
    }

}



