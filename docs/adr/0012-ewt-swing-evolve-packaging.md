# EWT ships the EWT↔Swing-Evolve integration as its own artifact, pinned to one swing-evolve

The Swing-Evolve integration (#59) needs a client that contains both Dart trees — swing-evolve's mirror and EWT's decoders — in one Flutter binary, the way ADR-0006 has EWT own the combined Evolve binary. Swing-Evolve's agent already knows how to start a client its jar carries (`dev/equo/swing/client/{client.tar.gz,client.properties}`, its `BundledClient`) and how to serve a web client (`dev/equo/swing/web/`, its `WebClient`), and it looks both up as class-path resources. A jar on the application's class path is searched before the `-javaagent` jar, which the JVM appends last, so an EWT jar that carries those two directories replaces swing-evolve's client without swing-evolve knowing EWT exists.

We chose to publish `dev.equo:ewt-swing-evolve:<ewtVersion>:<platform>` — the EWT core over comm, the `swingevolve` layer, and the combined client for one platform plus the combined web client — built against one exact swing-evolve (`dev.equo.swing:swing-evolve:<v>`, the plain `-javaagent` jar). An application adds the plain swing-evolve jar as `-javaagent` and this jar to its class path; nothing else. The same jar is the OSGi bundle of a p2 repository (`ewt-swing-evolve-p2/`).

- **Status**: proposed (phase 1: local build; CI and the release trigger are phase 2)
- **Date**: 2026-12-02
- **Deciders**: Equo EWT team

## Considered Options

| Option | Outcome |
|--------|---------|
| swing-evolve ships the combined client | Rejected by the owners: swing-evolve stays agnostic of EWT; EWT owns the combined binary (ADR-0006) |
| A swing-evolve hook to name another client (a property, an SPI) | Not needed: class-path precedence already does it, with no change to swing-evolve |
| Depend on swing-evolve's per-platform standalone jar | Rejected: it carries the stock client, which wins if it is earlier on the class path. The POM names the plain jar |
| EWT artifact on the class path, plain swing-evolve as `-javaagent` | **Chosen** |

## Consequences

- **Exact pin.** The client embeds swing-evolve's Dart, so an `ewt-swing-evolve` jar runs only with the swing-evolve it was built against: its POM depends on `dev.equo.swing:swing-evolve:<v>`, its manifest names it (`Swing-Evolve-Version`, `Require-Bundle … [v,v]`), and `client.properties` records the ref and the commit pub resolved. Each swing-evolve release must rebuild EWT (phase 2); the Gradle build takes `-PswingEvolveVersion`, and the Dart side follows it via a generated `pubspec_overrides.yaml` (`v<version>`, or `-PswingEvolveRef`).
- **No FFM in this jar.** swing-evolve's client is another process, so EWT is always comm here. The jar carries the release-11 core without the FFM layer and without `META-INF/services/dev.equo.ewt.NativeFactoryProvider`: on JDK ≥ 22 `Bootstrap` would otherwise ServiceLoad a provider class that is not there and fail with `ServiceConfigurationError`. The `ewtSwingEvolveJar` task checks this on every build. The integration's floor is swing-evolve's, JDK 21.
- **Client cache id.** `client.properties` `id` is `ewt-<ewtVersion>-se-<seVersion>-<platform>-<sha256 prefix>`: the prefix makes a rebuild of the same versions unpack into a new directory, as swing-evolve's own id does, instead of reusing a stale one.
- **Precedence is a class-path rule.** If a host also puts swing-evolve's standalone (client-carrying) jar earlier on the class path, its client wins. Accepted for now.
- **p2.** Same tooling as `ewt-evolve-p2` (the Eclipse p2 publisher apps from Gradle). It differs in two ways. First, there is no swing-evolve p2 repository to `require` from (Evolve has `feat.hybrid`), so the feature *includes* swing-evolve, wrapped as the bundle `dev.equo.swing.evolve` at the exact version. Second, there is no demo plugin: a Swing application has no Eclipse view to put one in. Per-platform content is handled as Evolve's is: one bundle per platform, `dev.equo.ewt.swingevolve.<ws>.<os>.<arch>`, with an `Eclipse-PlatformFilter`, and a feature entry per platform.
- **Open.** How an installed p2 product activates it (`-javaagent` on the wrapped bundle, the EWT bundle on the system class path) is the CLI's side and is not designed here. CI resolution of swing-evolve from its private registry and git repo needs a token, or ewt on swing-evolve's job-token allowlist.
