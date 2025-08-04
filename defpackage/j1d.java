package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class j1d extends f1d {
    public final String D0;
    public final boolean E0;
    public final List F0;

    public j1d(h1d h1dVar) {
        super(h1dVar);
        this.D0 = h1dVar.m;
        this.E0 = h1dVar.n;
        this.F0 = (List) h1dVar.o;
    }

    @Override // defpackage.f1d
    public final uo8 y() {
        uo8 uo8Var = new uo8();
        uo8Var.g = this.D0;
        uo8Var.u = this.E0;
        uo8Var.F = Collections.unmodifiableList(this.F0);
        return uo8Var;
    }
}
