package com.courseproject.servicecenter.client;

import java.util.List;

public interface IClientService {
    List<Client> getAllClients ();
    Client getClientById (Long id);
    Client createClient (Client client);
    boolean updateClient (Long id, Client updatedClient);
    boolean deleteClient (Long id);
}
