# Clause-to-phase map

XML Events, W3C Recommendation 14 October 2003. Pinned copy: `references/REC-xml-events-20031014.html`. The errata page at `https://www.w3.org/2003/10/REC-xml-events-20031014-errata` records two editorial corrections (an example typo in 3.1.1, and wording in Appendix B) and no normative change. There is no `markup:amends` individual.

Extractor section ids are in `ontology/extracted-manifest.txt`. Clause numbers below are the recommendation's own numbers. The extractor id `event-flow-desc` is the requirement-keyword sentence of clause 2. The extractor id `a-2-xml-events-module` is the listener declaration of clause A.2.

Namespace `https://hiltonroscoe.com/ns/gufo/xmlevents#`, prefix `xmlevents`. The XML Events namespace name in the recommendation is `http://www.w3.org/2001/xml-events`.

## Reference rows

gUFO and markup are spine imports. They are not rows of this table.

| Document | Cited edition | Ontology and modeled edition | Test and row |
|---|---|---|---|
| DOM Level 2 Events | 13 November 2000 | `https://hiltonroscoe.com/ns/gufo/dom#`, DOM Standard Review Draft published 15 June 2020 | T2. Citation. `markup:alignsWith` from the registration to `dom:EventListener` and from activation to `dom:EventDispatch`. This owner axiom is false of the registration: a DOM EventListener is an interface object. This owner axiom is false of activation: DOM event dispatch routes an event object. Not a subclass. Not an import |
| XML 1.0 | Second Edition, 6 October 2000 | `https://hiltonroscoe.com/ns/gufo/xml#`, XML 1.0 Fifth Edition, 26 November 2008 | T2. Citation. The document, the listener element, the host carrier, and the listener attribute align with the XML classes. This owner axiom is false of the document: an XML document has exactly one document element. This owner axiom is false of the element: an XML element has exactly one element type. Not a subclass. Not an import |
| Namespaces in XML | 14 January 1999 | `https://hiltonroscoe.com/ns/gufo/xmlns#`, Namespaces in XML 1.0 Third Edition, 8 December 2009 | T2. Citation. The namespace, the binding element, and the listener attribute align with the Namespaces classes. This owner axiom is false: those classes are the 2009 edition. Not a subclass. Not an import |
| XML Schema Part 2 | 2 May 2001 | none for that edition | T4. Citation. NMTOKEN, ID, IDREF, and anyURI are not declared here. The event type name is an `xsd:string` |
| RFC 2119 | March 1997 | none | T4. Citation. The keyword sentence adds no class |
| HTML 4.01 | 24 December 1999 | not incorporated | T4. Citation. No HTML class |
| SMIL 2.0 | 7 August 2001 | not incorporated | T4. Citation. No SMIL class |
| SVG 1.0 | 4 September 2001 | not incorporated | T4. Citation. No SVG class |
| XHTML 1.0 Second Edition | 26 January 2000, revised 1 August 2002 | not incorporated | T4. Citation. No XHTML class |
| Modularization of XHTML | 10 April 2001 | not incorporated | T4. Citation. The DTD is a grammar of the same module |
| Modularization of XHTML in XML Schema | Working Draft 3 October 2003 | not incorporated | T4. Citation. The draft is not axiomatized |

Grove, XDM, functions and operators, and serialization are not incorporated. Those IRIs are not imported.

## Phases

| Phase | Module | Leaves |
|---|---|---|
| P1 | `ontology/foundational.ttl` | None. The spine declares no domain class |
| P2 | `ontology/events.ttl` | Every leaf below |

The leaf enumeration is `ontology/clauses.ttl`. Coverage is `ontology/coverage.ttl`.

| Clause | Leaf | Status | What it names |
|---|---|---|---|
| 1 | yes | recorded | Design goals. The classes are in section 3 |
| 2 | yes | recorded | Requirement keywords, by the RFC 2119 citation |
| 2.1 | yes | encoded | Document conformance, the events document, the namespace |
| 2.2 | yes | encoded | Host-language conformance |
| 2.3 | yes | encoded | User-agent conformance |
| 3 | yes | encoded | The language, the recommendation, the listener element and attributes |
| 3.1 | yes | encoded | The element, the registration, the activation, the three keyword enumerations |
| 3.1.1 | yes | recorded | Examples |
| 3.2 | yes | encoded | Host carrier. `id` is not a global attribute |
| 3.2.1 | yes | recorded | Examples |
| 3.3 | yes | encoded | Handler, handler element, external handler |
| 3.3.1 | yes | recorded | Examples |
| 3.4 | yes | recorded | Defaulting is a procedure over a missing token |
| 3.5 | yes | recorded | No handler method is required |
| 3.6 | yes | encoded | Basic profile. The two restrictions are optional, not cardinalities |
| 4 | yes | recorded | Event-type names are advisory. DOM Level 2 names stay in that citation |
| A | yes | recorded | The DTD is a grammar of the same module |
| A.1 | yes | recorded | Qualified-name parameter entities |
| A.2 | yes | encoded | The same listener element and attributes |
| B | yes | recorded | The schema is a grammar. The modularization draft is not axiomatized |
| B.1 | yes | recorded | Schema datatypes of 2 May 2001 stay in that citation |
| B.2 | yes | encoded | The same listener element and attributes |
| C | no |  | Bibliography heading |
| C.1 | yes | recorded | Normative citations |
| C.2 | yes | recorded | Other citations |
| D | yes | recorded | Acknowledgments |

A listener element is a functional complex. It spells one registration, which is a relator, and it is not that relator. Activation is an event: the listener fires when the dispatch phase matches the phase keyword. Capture, default, stop, continue, cancel, and perform are enumerations, not subclasses. Omitted observer and handler values are not a new class. Dispatch phases are machine state in `eventb/`, not OWL classes.

Particular, then stereotype, is on each class in `ontology/events.ttl`.
