package com.aidude;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ArchitectureTest {
    @Test
    void checksModuleBoundariesAndCycles() {
        var modules = ApplicationModules.of(AiDudeApplication.class);
        assertTrue(modules.getModuleByName("llm").isPresent());
        assertTrue(modules.getModuleByName("security").isPresent());
        modules.verify();
    }

    @Test
    void publicContractsOnlyDependOnJavaAndTheirOwnPackage() {
        var classes = new com.tngtech.archunit.core.importer.ClassFileImporter()
                .withImportOption(new com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeTests())
                .importPackages("com.aidude");
        for (var pkg : new String[]{"com.aidude.llm", "com.aidude.security"}) {
            com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes()
                    .that().resideInAPackage(pkg)
                    .should().onlyDependOnClassesThat().resideInAnyPackage("java..", pkg)
                    .check(classes);
        }
    }
}
