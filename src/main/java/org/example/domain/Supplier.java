//package org.example.domain;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.List;
//
//@Entity
//@Table(name = "suppliers")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//
//public class Supplier {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//    private String name;
//    private Double ranking;
//
//    @OneToMany(mappedBy = "supplier")
//    private List<Item> items = new ArrayList<>();
//
//}
