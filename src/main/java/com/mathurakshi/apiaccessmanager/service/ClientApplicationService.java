package com.mathurakshi.apiaccessmanager.service;

import com.mathurakshi.apiaccessmanager.dto.ClientRequest;
import com.mathurakshi.apiaccessmanager.entity.ClientApplication;
import com.mathurakshi.apiaccessmanager.entity.Policy;
import com.mathurakshi.apiaccessmanager.exception.ResourceNotFoundException;
import com.mathurakshi.apiaccessmanager.repository.ClientApplicationRepository;
import com.mathurakshi.apiaccessmanager.repository.PolicyRepository;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;

@Service
public class ClientApplicationService {

    private final ClientApplicationRepository clientRepository;
    private final PolicyRepository policyRepository;

    public ClientApplicationService(ClientApplicationRepository clientRepository,
                                    PolicyRepository policyRepository) {
        this.clientRepository = clientRepository;
        this.policyRepository = policyRepository;
    }

    // Create client and generate API key
    public ClientApplication createClient(ClientRequest request) throws Exception {
        Policy policy = policyRepository.findById(request.getPolicyId())
                .orElseThrow(() -> new Exception("Policy not found"));

        ClientApplication client = new ClientApplication();
        client.setName(request.getName());
        client.setPolicy(policy);
        client.setApiKey(generateApiKey());
        client.setActive(true);

        return clientRepository.save(client);
    }

    // List all clients
    public List<ClientApplication> getAllClients() {
        return clientRepository.findAll();
    }

    // API key generator
    private String generateApiKey() {
        SecureRandom random = new SecureRandom();
        byte[] bytes = new byte[32];
        random.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    public ClientApplication updateClientStatus(Long clientId, boolean active) {
        ClientApplication client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found"));
        client.setActive(active);
        return clientRepository.save(client);
    }

    public String rotateApiKey(Long clientId) {
        ClientApplication client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found"));
        String newKey = generateApiKey();  // existing helper
        client.setApiKey(newKey);
        clientRepository.save(client);
        return newKey;
    }

    public ClientApplication getClientById(Long clientId) {
        return clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with id: " + clientId));
    }

    public ClientApplication assignPolicy(Long clientId, Long policyId) {
        ClientApplication client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found"));

        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new ResourceNotFoundException("Policy not found"));

        client.setPolicy(policy);
        return clientRepository.save(client);
    }

    public ClientApplication getClientByApiKey(String apiKey) {
        return clientRepository.findByApiKey(apiKey).orElse(null);
    }
}