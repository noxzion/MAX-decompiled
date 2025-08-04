package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import defpackage.c3d;
import defpackage.i4e;
import defpackage.j4e;
import defpackage.xa0;
import defpackage.zkb;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements zkb {
    public static final i4e a;
    public static final i4e b;
    public static final HashSet c;
    public static final HashSet d;

    static {
        i4e i4eVar = new i4e();
        j4e j4eVar = j4e.VGA;
        c3d.l(2, j4eVar, 0L, i4eVar);
        j4e j4eVar2 = j4e.PREVIEW;
        c3d.l(1, j4eVar2, 0L, i4eVar);
        j4e j4eVar3 = j4e.MAXIMUM;
        c3d.l(2, j4eVar3, 0L, i4eVar);
        a = i4eVar;
        i4e i4eVar2 = new i4e();
        i4eVar2.a(new xa0(1, j4eVar2, 0L));
        i4eVar2.a(new xa0(1, j4eVar, 0L));
        c3d.l(2, j4eVar3, 0L, i4eVar2);
        b = i4eVar2;
        c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO"));
        d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26"));
    }

    public static boolean e() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        Iterator it = d.iterator();
        while (it.hasNext()) {
            if (upperCase.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }
}
