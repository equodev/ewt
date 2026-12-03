# ewt-swing-evolve-p2: p2 repository for the EWT ↔ Swing-Evolve integration

Same tooling as `../ewt-evolve-p2`: a standalone Gradle build that drives the Eclipse p2 publisher
apps (no Tycho) over already-built jars. Design: `../docs/adr/0012-ewt-swing-evolve-packaging.md`.

```
feature  dev.equo.ewt.swingevolve.feature            (version = the ewt bundles' Bundle-Version)
 ├─ dev.equo.ewt.swingevolve.gtk.linux.x86_64        ┐ the ewt-swing-evolve jar of each platform,
 ├─ dev.equo.ewt.swingevolve.win32.win32.x86_64      │ as built by :ewt.api:ewtSwingEvolveJar
 ├─ dev.equo.ewt.swingevolve.cocoa.macosx.x86_64     │ (Eclipse-PlatformFilter; p2 installs the
 ├─ dev.equo.ewt.swingevolve.cocoa.macosx.aarch64    ┘ matching one)
 └─ dev.equo.swing.evolve  [v,v]                     the plain swing-evolve jar + an OSGi manifest
                                                      (agent attributes kept: still a -javaagent jar)
```

```bash
cd .. && ./gradlew -p ewt-swing-evolve-p2 assembleP2 \
    [-PewtSwingEvolveJarsDir=<dir with every platform's jar>] [-PswingEvolveJar=<swing-evolve-<v>.jar>] \
    [-PeclipseHome=<an Eclipse install>]
# → build/p2-repo   (publishP2 -Pp2Bucket=gs://… rsyncs it to <bucket>/<v>/p2 and <bucket>/latest/p2)
```

The swing-evolve version comes from the ewt jars' `Swing-Evolve-Version` (they must all agree). The
jar comes from `~/.m2` unless `-PswingEvolveJar` names it, and the build refuses one whose
`Implementation-Version` differs. CI: `ewt_swing_evolve_p2` assembles it and
`publish_ewt_swing_evolve_p2` publishes it to `https://dl.equo.dev/ewt/ewt-swing-evolve/{<v>,latest}/p2`.
