package androidx.camera.core.internal.compat.quirk;

import defpackage.xe6;
import defpackage.zkb;
import java.util.Iterator;

/* loaded from: classes.dex */
public interface SurfaceProcessingQuirk extends zkb {
    static boolean d(xe6 xe6Var) {
        Iterator it = xe6Var.k(SurfaceProcessingQuirk.class).iterator();
        while (it.hasNext()) {
            if (((SurfaceProcessingQuirk) it.next()).b()) {
                return true;
            }
        }
        return false;
    }

    default boolean b() {
        return true;
    }
}
