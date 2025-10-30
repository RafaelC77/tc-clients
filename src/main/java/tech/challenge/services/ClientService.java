package tech.challenge.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import tech.challenge.entities.ClientEntity;

import java.util.List;

@ApplicationScoped
public class ClientService {

    @Transactional
    public void saveClient(ClientEntity client) {
        ClientEntity.persist(client);
    }

    public ClientEntity getClientById(Long id) {
        return ClientEntity.findById(id);
    }

    public List<ClientEntity> getAllClients() {
        return ClientEntity.listAll();
    }
}
