package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class vq1 implements au, m48 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object o;

    public /* synthetic */ vq1(Object obj, int i, int i2, int i3) {
        this.o = obj;
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // defpackage.au
    public ch7 apply(Object obj) {
        w30 w30Var = ((zq1) this.o).n;
        int i = this.c;
        int i2 = this.a;
        int i3 = this.b;
        return ct0.w(new vr1(w30Var.e(i2, i3, i), (Executor) w30Var.g, i3));
    }

    @Override // defpackage.m48
    public void f(nn6 nn6Var, int i) {
        nn6Var.A0(((o48) this.o).c, i, this.a, this.b, this.c);
    }
}
