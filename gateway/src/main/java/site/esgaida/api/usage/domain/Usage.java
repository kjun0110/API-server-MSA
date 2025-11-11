package site.esgaida.api.usage.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Data
@Entity
@Table(name = "usages")
public class Usage {

    @Id
    private Long id;
    private String corporateName;
    private String supervisingAuthority;
    private String designationType;
    private String industry;
    private String ghge;
    private String energy;
    private String verification;
}

