// EWT-owned entrypoint of the combined binary (EWT → Swing-Evolve).
//
// Installs EWT as the provider for Swing-Evolve's foreign-region mount, then delegates to
// Swing-Evolve's main() (the client the JVM drives over the WebSocket). There is no runApp here —
// EWT's subtree is grafted into Swing-Evolve's mirror at the ForeignRegion node, over comm.
import 'package:swingflutter/main.dart' as swingevolve;

import 'ewt_swingevolve_glue.dart';

// The args are Swing-Evolve's own (bridge port, a secondary window's id): every engine the runner
// starts — one per window on desktop — runs this main, so each installs the builder for itself.
void main(List<String> args) {
  installForeignRegion();
  swingevolve.main(args);
}
