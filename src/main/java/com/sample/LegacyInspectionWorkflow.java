package com.sample;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.http.client.utils.URIBuilder;
import org.yaml.snakeyaml.Yaml;

/**
 * A multi-library compatibility fixture.
 *
 * Commons IO 2.6 declares IOException for isSymlink(File) and
 * toByteArray(String). Commons IO 2.14 removes those checked exceptions.
 * The two local recovery blocks below therefore fail compilation after the
 * approved security upgrade, while the JSON parsing recovery remains valid.
 */
public class LegacyInspectionWorkflow {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final Yaml yaml = new Yaml();

    public InspectionReport inspect(URL fileUrl, String yamlConfiguration, String jsonPayload, String endpoint)
            throws URISyntaxException {
        File file = FileUtils.toFile(fileUrl);

        boolean symbolicLink = FileUtils.isSymlink(file);

        byte[] payload = IOUtils.toByteArray(jsonPayload);

        JsonNode document;
        try {
            document = objectMapper.readTree(payload);
        } catch (IOException exception) {
            throw new IllegalArgumentException("Invalid inspection JSON", exception);
        }

        Map<?, ?> configuration = yaml.load(yamlConfiguration);
        String mode = String.valueOf(configuration.get("mode"));
        URI requestUri = new URIBuilder(endpoint).setParameter("mode", mode).build();
        int itemCount = document.path("items").size();

        return new InspectionReport(symbolicLink, mode, itemCount, requestUri);
    }

    public record InspectionReport(boolean symbolicLink, String mode, int itemCount, URI requestUri) {
    }
}
