package defpackage;

import java.util.TreeSet;

/* loaded from: classes.dex */
public final class ba7 {
    public final TreeSet a = new TreeSet(new xb4(6));
    public long b;

    public final void a(bv0 bv0Var, long j) {
        while (this.b + j > 104857600 && !this.a.isEmpty()) {
            vv0 vv0Var = (vv0) this.a.first();
            lgd lgdVar = (lgd) bv0Var;
            synchronized (lgdVar) {
                lgdVar.j(vv0Var);
            }
        }
    }

    public final void b(bv0 bv0Var, vv0 vv0Var) {
        this.a.add(vv0Var);
        this.b += vv0Var.c;
        a(bv0Var, 0L);
    }
}
