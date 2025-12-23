package com.youtaste.domain.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "REVIEWLIKE")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ReviewLikeEntity {

    @EmbeddedId
    private ReviewLikeId id;

}
