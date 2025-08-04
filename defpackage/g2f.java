package defpackage;

/* loaded from: classes.dex */
public final class g2f implements ls9 {
    public ot1 a;
    public boolean b;

    @Override // defpackage.ls9
    public final void a(Object obj) {
        e07.p("SourceStreamRequirementObserver can be updated from main thread only", gt0.C());
        boolean zEquals = Boolean.TRUE.equals((Boolean) obj);
        if (this.b == zEquals) {
            return;
        }
        this.b = zEquals;
        ot1 ot1Var = this.a;
        if (ot1Var != null) {
            if (zEquals) {
                ot1Var.o();
            } else {
                ot1Var.a();
            }
        }
    }

    @Override // defpackage.ls9
    public final void onError(Throwable th) {
    }
}
