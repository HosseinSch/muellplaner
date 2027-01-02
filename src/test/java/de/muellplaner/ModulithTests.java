package de.muellplaner;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ModulithTests {

    @Test
    void verifiesModularStructure() {
        ApplicationModules modules = ApplicationModules.of(MuellplanerApplication.class);
        modules.verify();
        assertTrue(modules.getModuleByName("bewohner").isPresent());
        assertTrue(modules.getModuleByName("abholtermine").isPresent());
        assertTrue(modules.getModuleByName("aufgabenplanung").isPresent());
    }
}
