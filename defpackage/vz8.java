package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vz8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ z63 Y;
    public final /* synthetic */ zz8 Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ long x0;
    public final /* synthetic */ long y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz8(a73 a73Var, zz8 zz8Var, long j, long j2, long j3, Continuation continuation) {
        super(2, continuation);
        this.Y = a73Var;
        this.Z = zz8Var;
        this.w0 = j;
        this.x0 = j2;
        this.y0 = j3;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vz8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vz8((a73) this.Y, this.Z, this.w0, this.x0, this.y0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            obj = ((a73) this.Y).awaitInternal(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jueVar;
            }
            wx3.H(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zz8 zz8Var = this.Z;
        if (zBooleanValue) {
            bv2 bv2Var = zz8Var.w0;
            this.X = 2;
            t52 t52VarL = ((aw2) bv2Var).l();
            z52 z52Var = z52.o;
            long j = this.w0;
            t52VarL.c(j, z52Var);
            t52VarL.h(j, false, new f00(this.x0, 1));
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        } else {
            kp2 kp2Var = (kp2) zz8Var.T0.getValue();
            this.X = 3;
            kp2Var.a(this.w0, this.y0, this);
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        }
        return jueVar;
    }
}
