package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final /* synthetic */ class x42 implements w1b, r3e {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x42(t52 t52Var, boolean z, boolean z2) {
        this.c = t52Var;
        this.a = z;
        this.b = z2;
    }

    @Override // defpackage.r3e
    public Object get() {
        return dhe.g((Context) this.c, this.a, this.b);
    }

    @Override // defpackage.w1b
    public boolean test(Object obj) {
        i22 i22Var = (i22) obj;
        t52 t52Var = (t52) this.c;
        t52Var.getClass();
        int i = i22Var.b.m;
        boolean z = this.a;
        return (i > 0 || (z && i22Var.f0())) && (this.b || !i22Var.S(((j2b) t52Var.n).a) || i22Var.y()) && !i22Var.D() && ((i22Var.b0() && i22Var.e0()) || (z && i22Var.f0()));
    }

    public /* synthetic */ x42(Context context, boolean z) {
        this.c = context;
        this.a = z;
        this.b = true;
    }
}
