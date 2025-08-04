package defpackage;

import kotlin.coroutines.Continuation;
import one.me.android.OneMeApplication;

/* loaded from: classes.dex */
public final class qy9 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ OneMeApplication Y;
    public final /* synthetic */ ry9 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy9(OneMeApplication oneMeApplication, ry9 ry9Var, Continuation continuation) {
        super(2, continuation);
        this.Y = oneMeApplication;
        this.Z = ry9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((qy9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new qy9(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            km4 km4VarN = km4.y0.n(this.Y);
            py9 py9Var = new py9(0, 0, ry9.class, this.Z, "weakActivities", "getWeakActivities()Ljava/util/concurrent/CopyOnWriteArrayList;");
            this.X = 1;
            km4VarN.getClass();
            Object objF = n1g.f(new vx2(km4VarN, py9Var, null), this);
            if (objF != pu3Var) {
                objF = jueVar;
            }
            if (objF == pu3Var) {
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
