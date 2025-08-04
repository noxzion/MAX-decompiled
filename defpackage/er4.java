package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class er4 implements dr4 {
    public final DynamicRangeProfiles a;

    public er4(Object obj) {
        this.a = (DynamicRangeProfiles) obj;
    }

    public static Set d(Set set) {
        if (set.isEmpty()) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long jLongValue = l.longValue();
            zq4 zq4Var = (zq4) ar4.a.get(l);
            e07.o(zq4Var, "Dynamic range profile cannot be converted to a DynamicRange object: " + jLongValue);
            hashSet.add(zq4Var);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // defpackage.dr4
    public final Set a() {
        return d(this.a.getSupportedProfiles());
    }

    @Override // defpackage.dr4
    public final DynamicRangeProfiles b() {
        return this.a;
    }

    @Override // defpackage.dr4
    public final Set c(zq4 zq4Var) {
        Long lA = ar4.a(zq4Var, this.a);
        e07.j("DynamicRange is not supported: " + zq4Var, lA != null);
        return d(this.a.getProfileCaptureRequestConstraints(lA.longValue()));
    }
}
