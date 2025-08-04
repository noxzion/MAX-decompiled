package defpackage;

import java.util.AbstractMap;
import java.util.Set;

/* loaded from: classes2.dex */
public final class bt6 extends AbstractMap {
    public final uze[] a;

    public bt6(uze[] uzeVarArr) {
        this.a = uzeVarArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new tr(this.a);
    }
}
