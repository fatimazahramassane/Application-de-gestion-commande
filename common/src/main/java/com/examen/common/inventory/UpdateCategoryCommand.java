package com.examen.common.inventory;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateCategoryCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
    private String description;
}
