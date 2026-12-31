
| Criterion            | Inheritance                    | Composition                    | Aggregation                    |

| Relationship         | is-a                           | part-of / "owns"               | has-a / "uses"                 |
|                      | (general -> specialized)       | (strong association)           | (weak association)             |

| Hierarchy / Roles    | Superclass (base) and          | Whole object owns              | Whole object references        |
|                      | Subclass (derived)             | Part object                    | independent object             |

| Object Lifecycle     | Defined at compile time via    | Dependent: part belongs to     | Independent: both objects      |
|                      | class hierarchy                | the whole and cannot be        | survive individually           |
|                      |                                | swapped out                    |                                |

| Java Syntax          | extends, super, @Override      | private final field            | Non-final field injected via   |
|                      |                                | initialized with owner         | constructor or setter          |

| Coupling             | Tightest                       | Strong                         | Loose                          |

| Code Reuse &         | Reuses superclass behavior;    | Protects mandatory internal    | Best for code reuse; allows    |
| Flexibility          | Java allows single inheritance | components                     | dynamic reassignment           |
|                      | only                           |                                |                                |

| Examples             | Student extends Person;        | Car owns Engine                | Car has Driver / Owner         |
|                      | Car extends Vehicle            |                                |                                |
