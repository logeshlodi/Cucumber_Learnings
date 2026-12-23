package io.github.logeshlodi.cucumber.support;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.DefaultDataTableCellTransformer;
import io.cucumber.java.DefaultDataTableEntryTransformer;
import io.cucumber.java.DefaultParameterTransformer;

import java.lang.reflect.Type;
import java.util.Map;

/**
 * Default transformers: one place that tells Cucumber how to convert text to
 * any Java type nobody wrote a specific converter for.
 *
 * <p>Without these, every record or enum used in a step needs its own
 * {@code @ParameterType} or {@code @DataTableType}. With them, Jackson does
 * the mapping. A glue path may contain only one of each default transformer,
 * which is why they live together in this class.
 *
 * <p>Trade-off: defaults are convenient but less explicit. Specific
 * converters (like {@code DataSteps#course}) still win, so keep them for
 * types with real parsing rules.
 */
public class JacksonTransformers {

    private final ObjectMapper objectMapper = new ObjectMapper();

    /** Used for the anonymous {@code {}} parameter and for regex groups. */
    @DefaultParameterTransformer
    public Object defaultParameter(String fromValue, Type toValueType) {
        return objectMapper.convertValue(fromValue, objectMapper.constructType(toValueType));
    }

    /** Used for table rows mapped to a type with no {@code @DataTableType}. */
    @DefaultDataTableEntryTransformer
    public Object defaultEntry(Map<String, String> fromValue, Type toValueType) {
        return objectMapper.convertValue(fromValue, objectMapper.constructType(toValueType));
    }

    /** Used for single cells, for example {@code List<Difficulty>}. */
    @DefaultDataTableCellTransformer
    public Object defaultCell(String fromValue, Type toValueType) {
        return objectMapper.convertValue(fromValue, objectMapper.constructType(toValueType));
    }
}
