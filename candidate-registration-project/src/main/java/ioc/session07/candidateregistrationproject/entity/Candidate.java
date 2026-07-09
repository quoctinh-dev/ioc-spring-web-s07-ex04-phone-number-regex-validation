package ioc.session07.candidateregistrationproject.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "candidate")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "candidate_id")
    private Long id;

    @Column(name = "candidate_name", nullable = false)
    private String fullName;

    @Column(name = "email", unique = true,nullable = false,length = 100)
    private String email;

    private Integer age;
    @Column(name = "years_of_experience")
    private Integer yearsOfExperience;

    @Column(name = "address")
    private String address;

    @Column(name = "bio", length = 200)
    private String bio;

    @Column(name = "phone", unique = true, length = 15)
    private String phone;

}
