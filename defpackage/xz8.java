package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xz8 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ zz8 Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ long x0;
    public final /* synthetic */ long y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz8(zz8 zz8Var, long j, long j2, long j3, Continuation continuation) {
        super(2, continuation);
        this.Z = zz8Var;
        this.w0 = j;
        this.x0 = j2;
        this.y0 = j3;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xz8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xz8 xz8Var = new xz8(this.Z, this.w0, this.x0, this.y0, continuation);
        xz8Var.Y = obj;
        return xz8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        zz8 zz8Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            ou3Var = (ou3) this.Y;
            bv2 bv2Var = zz8Var.w0;
            this.Y = ou3Var;
            this.X = 1;
            t52 t52VarL = ((aw2) bv2Var).l();
            Long l = new Long(this.w0);
            t52VarL.getClass();
            t52VarL.c(l.longValue(), z52.o);
            t52VarL.h(l.longValue(), false, new ak0(18));
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jueVar;
            }
            ou3Var = (ou3) this.Y;
            wx3.H(obj);
        }
        a73 a73VarA = z3d.a();
        xs7.c(ou3Var, ((n3a) zz8Var.Y).b().plus(sk9.a), ru3.c, new vz8(a73VarA, this.Z, this.w0, this.x0, this.y0, null));
        zr7 zr7VarC = ((n3a) zz8Var.Y).c();
        wz8 wz8Var = new wz8(zz8Var, a73VarA, null);
        this.Y = null;
        this.X = 2;
        return xs7.U(zr7VarC, wz8Var, this) == pu3Var ? pu3Var : jueVar;
    }
}
