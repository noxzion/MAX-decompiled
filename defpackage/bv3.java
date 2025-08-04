package defpackage;

import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class bv3 extends l5e implements i26 {
    public final /* synthetic */ Callable X;
    public final /* synthetic */ yv1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv3(Callable callable, zv1 zv1Var, Continuation continuation) {
        super(2, continuation);
        this.X = callable;
        this.Y = zv1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        bv3 bv3Var = (bv3) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        bv3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new bv3(this.X, (zv1) this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        yv1 yv1Var = this.Y;
        wx3.H(obj);
        try {
            yv1Var.resumeWith(this.X.call());
        } catch (Throwable th) {
            yv1Var.resumeWith(new kcc(th));
        }
        return jue.a;
    }
}
