package defpackage;

import java.util.TreeSet;

/* loaded from: classes.dex */
public final class ca7 implements kv0 {
    public final long a;
    public final TreeSet b = new TreeSet(new xb4(7));
    public long c;

    public ca7(long j) {
        this.a = j;
    }

    @Override // defpackage.kv0
    public final void a(av0 av0Var, wv0 wv0Var) {
        this.b.remove(wv0Var);
        this.c -= wv0Var.c;
    }

    @Override // defpackage.kv0
    public final void b(av0 av0Var, wv0 wv0Var) {
        this.b.add(wv0Var);
        this.c += wv0Var.c;
        e(av0Var, 0L);
    }

    @Override // defpackage.kv0
    public final void c(av0 av0Var, String str, long j, long j2) {
        if (j2 != -1) {
            e(av0Var, j2);
        }
    }

    @Override // defpackage.kv0
    public final void d(av0 av0Var, wv0 wv0Var, pgd pgdVar) {
        a(av0Var, wv0Var);
        b(av0Var, pgdVar);
    }

    public final void e(av0 av0Var, long j) {
        while (this.c + j > this.a && !this.b.isEmpty()) {
            wv0 wv0Var = (wv0) this.b.first();
            mgd mgdVar = (mgd) av0Var;
            synchronized (mgdVar) {
                mgdVar.m(wv0Var);
            }
        }
    }
}
