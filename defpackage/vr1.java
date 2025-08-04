package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class vr1 implements vs1 {
    public final Executor a;
    public final yr1 b;
    public final int c;

    public vr1(yr1 yr1Var, Executor executor, int i) {
        this.b = yr1Var;
        this.a = executor;
        this.c = i;
    }

    @Override // defpackage.vs1
    public final ch7 a() {
        j36 j36VarA = j36.a(this.b.a(this.c));
        sr1 sr1Var = new sr1(1);
        j36VarA.getClass();
        return ct0.N(j36VarA, new e3(sr1Var), this.a);
    }

    @Override // defpackage.vs1
    public final ch7 b() {
        return hwf.f(new rgc(25, this));
    }
}
