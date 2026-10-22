// EWT ↔ Swing-Evolve glue (EWT side; dependency EWT → Swing-Evolve).
// Fills Swing-Evolve's foreignRegionBuilder hook (swing-evolve ADR-040) with an EWT subtree driven over the
// session comm. Unlike the Evolve glue there is no FFM/native branch: Swing-Evolve is always
// out-of-process, so EWT always renders over comm (VEwt* / EwtNode), on both native and web.
import 'package:swingflutter/swingflutter.dart';

import 'ewt_swingevolve_region.dart';

/// Registers EWT as the provider for Swing-Evolve's foreign-region mount. The builder is handed the
/// region's compId and the session comm; the comm is the transport EWT drives its subtree over
/// (swing-evolve ADR-040 §2/§3), so no global lookup is needed.
void installForeignRegion() {
  foreignRegionBuilder =
      (int id, SwingCommBase comm) => EwtSwingEvolveRegion(id: id, comm: comm);
}
