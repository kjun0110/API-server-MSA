package site.esgaida.api.soccer.stadium.domain;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import site.esgaida.api.soccer.schedule.domain.Schedule;
import site.esgaida.api.soccer.team.domain.Team;

@Data
@Entity
@Table(name = "stadiums")
public class Stadium {

    @Id
    private Long id;

    private String stadium_uk;

    private String stadiumName;

    private String hometeamUk;

    private Integer seatCount;

    private String address;

    private String ddd;

    private String tel;

    @OneToOne(mappedBy = "stadium")
    private Team team;

    @OneToMany (mappedBy = "stadium")
    private List<Schedule> schedules;
}
