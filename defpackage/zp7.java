package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zp7 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kq7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp7(kq7 kq7Var, Continuation continuation) {
        super(2, continuation);
        this.Y = kq7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zp7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zp7(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            kq7 kq7Var = this.Y;
            v11 v11Var = new v11(new ArrayList(), new nl5((pj5) kq7Var.o.getValue(), 2), new vp7(3, null, 0));
            xp7 xp7Var = new xp7(kq7Var, 0);
            this.X = 1;
            Object objC = v11Var.c(new sc5(xp7Var, 17), this);
            if (objC != pu3Var) {
                objC = jueVar;
            }
            if (objC == pu3Var) {
                return pu3Var;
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
