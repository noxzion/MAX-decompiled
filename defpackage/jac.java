package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class jac {
    public final mxb X;
    public final vu5 a;
    public final ws6 b;
    public final long c;
    public final List o;

    public jac(vu5 vu5Var, List list, vuc vucVar, ArrayList arrayList) {
        swb.e(!list.isEmpty());
        this.a = vu5Var;
        this.b = ws6.j(list);
        this.o = arrayList == null ? Collections.emptyList() : Collections.unmodifiableList(arrayList);
        this.X = vucVar.a(this);
        this.c = mze.J(vucVar.b, 1000000L, vucVar.a);
    }

    public abstract String a();

    public abstract vy3 c();

    public abstract mxb d();
}
