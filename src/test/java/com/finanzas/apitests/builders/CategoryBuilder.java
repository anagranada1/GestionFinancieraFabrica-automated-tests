package com.finanzas.apitests.builders;

import com.finanzas.apitests.models.CategoryRequest;
import net.datafaker.Faker;

/**
 * Data builder producing dynamic, valid category data for each run.
 * The generated name is unique to avoid collisions across executions.
 */
public class CategoryBuilder {

    private static final Faker FAKER = new Faker();

    private String name;

    private CategoryBuilder() {
        this.name = FAKER.commerce().department() + " " + FAKER.number().digits(4);
    }

    public static CategoryBuilder aCategory() {
        return new CategoryBuilder();
    }

    public CategoryBuilder withName(String name) {
        this.name = name;
        return this;
    }

    /** Build a unique name from a base label coming from an Examples table. */
    public CategoryBuilder withNameBasedOn(String base) {
        this.name = base + " " + FAKER.number().digits(4);
        return this;
    }

    public CategoryRequest build() {
        return new CategoryRequest(name);
    }
}
