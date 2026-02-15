package com.courseproject.servicecenter.client;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService implements IClientService {
    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public List<Client> getAllClients () {
        return clientRepository.findAll();
    }

    @Override
    public Client getClientById (Long id) {
        return clientRepository.findById(id).orElse(null);
    }

    @Override
    public Client createClient (Client client) {
        return clientRepository.save(client);
    }

    @Override
    public boolean updateClient (Long id, Client updatedClient) {
        Optional<Client> clientOptional = clientRepository.findById(id);
        if (clientOptional.isPresent()) {
            Client client = clientOptional.get();
            client.setFullName(updatedClient.getFullName());
            client.setPhone(updatedClient.getPhone());
            client.setEmail(updatedClient.getEmail());
            clientRepository.save(client);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteClient(Long id) {

        if (!clientRepository.existsById(id)) {
            return false;
        }

        clientRepository.deleteById(id);
        return true;
    }

}

