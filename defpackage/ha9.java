package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ha9 implements p3e, Serializable {
    public final int a;

    public ha9(int i) {
        ete.l(i, "expectedValuesPerKey");
        this.a = i;
    }

    @Override // defpackage.p3e
    public final Object get() {
        return new ArrayList(this.a);
    }
}
