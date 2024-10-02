//package org.example.identityservice.entity;
//
//import jakarta.persistence.*;
//import lombok.Data;
//
//import java.util.Objects;
//import java.util.UUID;
//
//@Entity
//@Table(name = "USER_MODELS", schema = "PUBLIC")
//@Data
//public class UserModel {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column
//    private Long id;
//
//    @Column
//    private String uuid;
//
//    @Column
//    private String email;
//
//    @Column
//    private String password;
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof UserModel user)) return false;
//        return Objects.equals(id, user.id) && Objects.equals(uuid, user.uuid) && Objects.equals(email, user.email)
//                && Objects.equals(password, user.password);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(id, uuid, email, password);
//    }
//}
