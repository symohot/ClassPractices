package com.mftplus.second.model.entity;

import lombok.*;

import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Account {
    private UUID id;
    private long balance;
}
