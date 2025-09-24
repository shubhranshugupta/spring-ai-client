package io.github.shubhranshugupta.mcpclient.model;

import java.util.List;

public record GeometryAlignmentInput(String sourceWkt, String targetWkt, String sourceFeatureId, List<String> adjacentSourceFeatureIds) {

}
