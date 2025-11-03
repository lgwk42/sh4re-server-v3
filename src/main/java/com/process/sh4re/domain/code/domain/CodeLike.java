package com.process.sh4re.domain.code.domain;

import com.process.sh4re.global.domain.Base;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "code_like", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"code_id", "user_id"})
})
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CodeLike extends Base {
    @NotNull
    private Long codeId;

    @NotNull
    private Long userId;
}