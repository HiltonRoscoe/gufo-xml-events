# gUFO-XML Events

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/xmlevents#`. Turtle prefix `xmlevents`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary. Glossary generation, content-model automata, and infoset lowering are not part of the harness. Add them here only when this specification needs them.


The pinned edition is XML Events, W3C Recommendation 14 October 2003, in `references/REC-xml-events-20031014.html`. The errata page at `https://www.w3.org/2003/10/REC-xml-events-20031014-errata` records two editorial corrections and no normative change. The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file under `references/` and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`. `gufo-harness-html` is a test dependency. A PDF edition adds `com.hiltonroscoe.gufo:gufo-harness-pdf` and is not part of that comparison.

The ontology and the explanatory text are CC BY 4.0. See `LICENSE`. The pinned recommendation remains a W3C document.

A listener element spells one registration and is not that registration. Activation is an event. DOM Level 2 Events (13 November 2000), XML 1.0 Second Edition (6 October 2000), and Namespaces in XML (14 January 1999) are citations of editions other than the ones already modeled. They are not imported. `ontology/alignment.ttl` states `markup:alignsWith`. `ontology/citations.ttl` records both edition strings. The sibling checkout `../gufo-citation` supplies the citation vocabulary. Camille text under `eventb/` is the Event-B source. Rodin saves are not committed.


```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `xmlevents:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.


```
references/REC-xml-events-20031014.html
ontology/foundational.ttl      Phase 1 spine. Imports gUFO and markup. No domain class
ontology/events.ttl            Phase 2. Listener element, registration, activation
ontology/events-abox.ttl       one sample registration
ontology/alignment.ttl         markup:alignsWith only
ontology/citations.ttl         cited edition and modeled edition
ontology/clauses.ttl           leaf manifest
ontology/coverage.ttl          one Coverage- entry per leaf
ontology/extracted-manifest.txt
ontology/provisions.tsv
cq/                            competency-question catalogs the gate executes
eventb/                        Camille text and eventb-coverage rows
docs/clause-map.md
tests are under src/test/java
ci/gate.ps1
```

The spine declares no domain class. Domain classes are in `ontology/events.ttl`. A normative production is encoded, or recorded with a rationale that names an expressivity limit.
