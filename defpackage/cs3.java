package defpackage;

/* loaded from: classes2.dex */
public final class cs3 implements vr3 {
    public final String a;
    public final s16 b;
    public final s16 c;

    public cs3(String str, gq0 gq0Var, gq0 gq0Var2) {
        this.a = str;
        this.b = gq0Var;
        this.c = gq0Var2;
    }

    @Override // defpackage.vr3
    public final void a(rr3 rr3Var, rr3 rr3Var2, boolean z) {
        if (hhd.f(rr3Var != null ? rr3Var.getInstanceId() : null, this.a) && z) {
            this.b.invoke();
        }
    }

    @Override // defpackage.vr3
    public final void b(rr3 rr3Var, rr3 rr3Var2, boolean z) {
        if (!hhd.f(rr3Var2 != null ? rr3Var2.getInstanceId() : null, this.a) || z) {
            return;
        }
        this.c.invoke();
    }
}
