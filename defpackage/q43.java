package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q43 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ r43 Y;
    public final /* synthetic */ gv6 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q43(r43 r43Var, gv6 gv6Var, Continuation continuation) {
        super(2, continuation);
        this.Y = r43Var;
        this.Z = gv6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((q43) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new q43(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        t00 t00Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        m43 k43Var = null;
        gv6 gv6Var = this.Z;
        r43 r43Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            ju3 ju3VarB = ((n3a) r43Var.b).b();
            p43 p43Var = new p43(r43Var, gv6Var, null);
            this.X = 1;
            obj = xs7.U(ju3VarB, p43Var, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        xm8 xm8Var = (xm8) obj;
        jue jueVar = jue.a;
        if (xm8Var == null) {
            return jueVar;
        }
        o10 o10VarA = xm8Var.a.a(j10.b);
        if (o10VarA != null && (t00Var = o10VarA.c) != null) {
            s00 s00Var = t00Var.a;
            int i2 = s00Var == null ? -1 : o43.$EnumSwitchMapping$0[s00Var.ordinal()];
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                k43Var = new k43(gv6Var.b);
            } else if (i2 == 4 || i2 == 5) {
                k43Var = new l43(gv6Var.b);
            }
            if (k43Var == null) {
                return jueVar;
            }
            r43Var.a(k43Var);
        }
        return jueVar;
    }
}
