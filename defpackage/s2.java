package defpackage;

import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class s2 extends AbstractMap implements Map, d77 {
    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new da3((ea3) this, new vg0(9));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new da3((ea3) this, new vg0(8));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return ea3.b.get((ea3) this);
    }
}
