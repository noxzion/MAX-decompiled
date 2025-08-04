package defpackage;

import java.util.Collection;

/* loaded from: classes.dex */
public abstract class gs6 extends zs6 {
    @Override // defpackage.zs6
    public final ns6 e() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.zs6
    /* renamed from: i */
    public final ns6 values() {
        return ((d8c) this).x0.keySet();
    }

    @Override // defpackage.zs6, java.util.Map
    public final Collection values() {
        return ((d8c) this).x0.keySet();
    }
}
