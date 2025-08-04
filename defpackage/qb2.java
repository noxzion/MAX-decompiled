package defpackage;

import java.io.File;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class qb2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zb2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb2(zb2 zb2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = zb2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((qb2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new qb2(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            zb2 zb2Var = this.Y;
            ob2 ob2Var = (ob2) zb2Var.D0.getAndUpdate(new pb2(0));
            if (ob2Var == null) {
                return jueVar;
            }
            ak4 ak4Var = ob2Var.d;
            ak4Var.getClass();
            if ((ak4Var == ak4.b || ak4Var == ak4.c) && !ob2Var.e) {
                j5e j5eVar = (j5e) zb2Var.Y.getValue();
                File fileS = ((mg5) ((bf5) zb2Var.w0.getValue())).s(ob2Var.b);
                this.X = 1;
                if (j5eVar.a.c(fileS, ob2Var.c, this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
