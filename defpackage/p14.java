package defpackage;

import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class p14 {
    public static final /* synthetic */ int g = 0;
    public final o14 a;
    public final Runnable b;
    public final u16 c;
    public final qmc d;
    public final ajb e;
    public c97 f;

    static {
        int i = zp4.o;
        mt0.P(100, eq4.MILLISECONDS);
    }

    public p14(o14 o14Var, tg0 tg0Var, u16 u16Var) {
        qmc qmcVarA = cnc.a();
        this.a = o14Var;
        this.b = tg0Var;
        this.c = u16Var;
        this.d = qmcVarA;
        this.e = new ajb();
        a();
    }

    public final void a() {
        o14 o14Var = this.a;
        if (!(o14Var instanceof o14)) {
            throw new NoWhenBranchMatchedException();
        }
        nu9 nu9VarN = this.e.t(zp4.e(o14Var.a), TimeUnit.MILLISECONDS).n(this.d);
        c97 c97Var = new c97(new lhd(12, this), new mod(12, this), z3d.i);
        nu9VarN.a(c97Var);
        this.f = c97Var;
    }
}
