package com.youtaste.domain.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
@EqualsAndHashCode
public class ReviewLikeId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "EVL_SN", nullable = false)
    private int evlSn;

    @Column(name = "USER_SN", nullable = false)
    private int userSn;

    public ReviewLikeId(int evlSn, int userSn) {
        this.evlSn = evlSn;
        this.userSn = userSn;
    }
}

