package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gy8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zz8 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy8(zz8 zz8Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gy8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gy8(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        long j = this.Z;
        zz8 zz8Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            n76 n76Var = (n76) zz8Var.d1.getValue();
            this.X = 1;
            obj = n76.a(n76Var, j, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        tf3 tf3Var = (tf3) obj;
        long jS = ((lqc) zz8Var.D0).s();
        l05 l05Var = zz8Var.y1;
        if (j == jS) {
            taf.o(l05Var, new ked(new hge(cic.w2), 0, null, 6));
        } else if (tf3Var == null || tf3Var.k() != 0 || tf3Var.w()) {
            taf.o(l05Var, new ked(new hge(c7a.M0), 0, null, 6));
        } else {
            bx8.c.getClass();
            taf.o(zz8Var.B1, new a34(":profile?id=" + j + "&type=contact"));
        }
        return jue.a;
    }
}
