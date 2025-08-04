package androidx.work;

import defpackage.jx6;
import defpackage.x3a;
import defpackage.zy3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OverwritingInputMerger extends jx6 {
    @Override // defpackage.jx6
    public final zy3 a(ArrayList arrayList) {
        x3a x3aVar = new x3a(9);
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            map.putAll(Collections.unmodifiableMap(((zy3) it.next()).a));
        }
        x3aVar.I(map);
        return x3aVar.k();
    }
}
