package defpackage;

import java.lang.ref.WeakReference;
import java.util.Set;

/* loaded from: classes.dex */
public final class p07 extends n07 {
    public final q07 b;
    public final WeakReference c;

    public p07(q07 q07Var, n07 n07Var) {
        super(n07Var.a);
        this.b = q07Var;
        this.c = new WeakReference(n07Var);
    }

    @Override // defpackage.n07
    public final void a(Set set) {
        n07 n07Var = (n07) this.c.get();
        if (n07Var == null) {
            this.b.c(this);
        } else {
            n07Var.a(set);
        }
    }
}
