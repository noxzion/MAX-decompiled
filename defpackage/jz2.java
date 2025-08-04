package defpackage;

/* loaded from: classes2.dex */
public final class jz2 {
    public final t97 a;
    public final t97 b;

    public jz2(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
    }

    public final void a(long j, long j2) {
        udd.p("jz2", "clearChat id=%d, time=%d", Long.valueOf(j), Long.valueOf(j2));
        ((t52) this.a.getValue()).o(j, j2);
        ((p7a) this.b.getValue()).d(j);
    }
}
