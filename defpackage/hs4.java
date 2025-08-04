package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class hs4 {
    public final ws6 a;
    public final boolean b;

    public hs4(gs4 gs4Var, gs4... gs4VarArr) {
        ts6 ts6Var = new ts6(4);
        ts6Var.a(gs4Var);
        ts6Var.b(gs4VarArr);
        this(ts6Var.j());
    }

    public hs4(List list) {
        oyb.d(!list.isEmpty());
        this.a = ws6.j(list);
        this.b = false;
    }
}
