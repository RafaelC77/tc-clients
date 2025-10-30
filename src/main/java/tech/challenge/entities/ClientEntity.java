package tech.challenge.entities;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "clients")
public class ClientEntity extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID clientId;

    @Column(length = 11, nullable = false)
    private String cpf;

    @Column
    private String name;

    @Column
    private String phone;

    @Column
    private String email;

    @Column
    private int age;

    @Column
    private String address;

    public UUID getClientId() { return clientId;}

    public void setClientId(UUID clientId) { this.clientId = clientId;}

    public String getCpf() { return cpf;}

    public void setCpf(String cpf) { this.cpf = cpf;}

    public String getName() { return name;}

    public void setName(String name) { this.name = name;}

    public String getPhone() { return phone;}

    public void setPhone(String phone) { this.phone = phone;}

    public String getEmail() { return email;}

    public void setEmail(String email) { this.email = email;}

    public int getAge() { return age;}

    public void setAge(int age) { this.age = age;}

    public String getAddress() { return address;}

    public void setAddress(String address) { this.address = address;}
}
