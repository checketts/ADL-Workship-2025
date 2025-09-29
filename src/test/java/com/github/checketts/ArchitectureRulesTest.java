package com.github.checketts;

import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static org.junit.jupiter.api.Assertions.assertTrue;

@AnalyzeClasses(packages = "com.github.checketts")
public class ArchitectureRulesTest {

    // Enforce: CLASSES are only CONTAINED within SUBDOMAIN within DOMAINS
    // Interpreted as: no classes should live directly in the root package `com.github.checketts`.
    @Test
    public void no_classes_in_root_package() {
        JavaClasses imported = new ClassFileImporter().importPackages("com.github.checketts");
        List<String> offenders = imported.stream()
                .map(JavaClass::getPackageName)
                .filter(pkg -> pkg.equals("com.github.checketts"))
                .toList();

        assertTrue(offenders.isEmpty(), "Classes must not be declared directly in package com.github.checketts: " + offenders);
    }

    // Enforce: ASSERT (Question Sender DEPENDS ONLY ON Test Loader)
    // Interpreted as: classes in package ..question_sender.. should only depend on loader package (and allowed system/test/archunit packages)
    @ArchTest
    public static final ArchRule question_sender_only_depends_on_loader =
            classes().that().resideInAPackage("com.github.checketts..question_sender..")
                    .should().onlyDependOnClassesThat().resideInAnyPackage(
                            "com.github.checketts..loader..",
                            "com.github.checketts..question_sender.."
                    );

    // A small smoke rule: keep test classes in test packages
    @ArchTest
    public static final ArchRule tests_should_reside_in_test_packages =
            noClasses().that().resideInAPackage("com.github.checketts..test..")
                    .should().dependOnClassesThat().resideOutsideOfPackage("com.github.checketts..test..");
}
