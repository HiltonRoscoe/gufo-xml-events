package com.hiltonroscoe.gufo.xmlevents;

import com.hiltonroscoe.gufo.harness.eventb.CamilleProject;
import com.hiltonroscoe.gufo.harness.eventb.EventBText;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Camille text is the Event-B source. The test generates the Rodin save
 * and checks the coverage-row guards and actions. Reasoned Turtle does not
 * name the Event-B vocabulary.
 */
class EventBBehaviorTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final String VOCABULARY = "https://hiltonroscoe.com/ns/gufo/eventb-coverage#";
    private static final String CLOSURE = "https://hiltonroscoe.com/ns/gufo/xmlevents#events";
    private static final String SPINE = "https://hiltonroscoe.com/ns/gufo/xmlevents#";
    private static final Pattern RATIONALE = Pattern.compile("ebcov:rationale \"([^\"]*)\"");

    @Test
    void reasonedModulesDoNotNameTheEventBVocabulary() throws Exception {
        for (String file : List.of(
                "ontology/foundational.ttl",
                "ontology/foundational-abox.ttl",
                "ontology/events.ttl",
                "ontology/events-abox.ttl",
                "ontology/alignment.ttl",
                "ontology/citations.ttl",
                "ontology/clauses.ttl",
                "ontology/coverage.ttl",
                "cq/foundational-cq.ttl",
                "cq/events-cq.ttl",
                "cq/citations-cq.ttl")) {
            String text = Files.readString(ROOT.resolve(file), StandardCharsets.UTF_8);
            assertFalse(text.contains(VOCABULARY), file);
            assertFalse(text.contains("eventb/"), file);
            assertFalse(text.contains("xmlevents:Document"), file);
        }
    }

    @Test
    void registriesDoNotImportTheClosure() throws Exception {
        try (var paths = Files.list(ROOT.resolve("eventb"))) {
            for (Path file : paths.filter(path -> path.toString().endsWith(".ttl")).toList()) {
                String text = Files.readString(file, StandardCharsets.UTF_8);
                assertTrue(text.contains("owl:imports <" + VOCABULARY + ">"), file.toString());
                assertFalse(text.contains("owl:imports <" + CLOSURE + ">"), file.toString());
                assertFalse(text.contains("owl:imports <" + SPINE + ">"), file.toString());
                Matcher rationales = RATIONALE.matcher(text);
                assertTrue(rationales.find(), file.toString());
                rationales.reset();
                while (rationales.find()) {
                    assertTrue(rationales.group(1).startsWith("event: "), file + " " + rationales.group(1));
                }
            }
        }
    }

    @Test
    void activationMatchesThePhaseKeyword() throws Exception {
        Path project = check("listener-activation", "listener-activation-coverage.ttl", List.of(
                "xmlevents:EventB-activate",
                "xmlevents:EventB-activate-capture",
                "xmlevents:EventB-activate-target",
                "xmlevents:EventB-activate-bubble",
                "xmlevents:EventB-glue"));
        String context = Files.readString(project.resolve("XmlEventsListenerActivation.buc"), StandardCharsets.UTF_8);
        assertTrue(context.contains("partition(PhaseKeyword,{phaseCapture},{phaseDefault})"), context);
        String concrete = Files.readString(project.resolve("ListenerActivation_flag.bum"), StandardCharsets.UTF_8);
        assertTrue(concrete.contains("phase=activated⇔activatedFlag=TRUE"), concrete);
        assertTrue(concrete.contains("org.eventb.core.target=\"activate\""), concrete);
    }

    @Test
    void stopEndsThePathAndContinueKeepsIt() throws Exception {
        Path project = check("propagation-stop", "propagation-stop-coverage.ttl", List.of(
                "xmlevents:EventB-stop",
                "xmlevents:EventB-proceed",
                "xmlevents:EventB-stop-capture",
                "xmlevents:EventB-proceed-keep"));
        String concrete = Files.readString(project.resolve("PropagationStop_flag.bum"), StandardCharsets.UTF_8);
        assertTrue(concrete.contains("phase=stopped⇔stoppedFlag=TRUE"), concrete);
        assertTrue(concrete.contains("phase ≔ phase"), concrete);
        assertTrue(concrete.contains("phase ≔ stopped"), concrete);
    }

    @Test
    void defaultActionRunsOnlyWhenCancelable() throws Exception {
        Path project = check("default-action", "default-action-coverage.ttl", List.of(
                "xmlevents:EventB-apply",
                "xmlevents:EventB-apply-cancel",
                "xmlevents:EventB-apply-perform"));
        String concrete = Files.readString(project.resolve("DefaultAction_flag.bum"), StandardCharsets.UTF_8);
        assertTrue(concrete.contains("keyword=defaultActionCancel"), concrete);
        assertTrue(concrete.contains("keyword=defaultActionPerform"), concrete);
        assertTrue(concrete.contains("cancelable=TRUE"), concrete);
        assertTrue(concrete.contains("phase=applied⇔appliedFlag=TRUE"), concrete);
    }

    private static Path check(String directory, String registryName, List<String> ids) throws Exception {
        Path project = CamilleProject.generate(ROOT.resolve("eventb").resolve(directory));
        String registry = Files.readString(ROOT.resolve("eventb").resolve(registryName), StandardCharsets.UTF_8);
        Set<String> found = EventBText.check(project, registry, "xmlevents:EventB-");
        for (String id : ids) {
            assertTrue(found.contains(id), id + " in " + found);
        }
        return project;
    }
}
