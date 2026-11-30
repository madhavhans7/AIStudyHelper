package com.aistudyhelper.model;

import java.util.List;

public record ComparisonResult(List<AgreementPoint> agreements, List<DifferencePoint> differences) {
}
