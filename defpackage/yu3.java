package defpackage;

import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class yu3 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ boolean Z = false;
    public final /* synthetic */ aec w0;
    public final /* synthetic */ String[] x0;
    public final /* synthetic */ Callable y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu3(aec aecVar, String[] strArr, Callable callable, Continuation continuation) {
        super(2, continuation);
        this.w0 = aecVar;
        this.x0 = strArr;
        this.y0 = callable;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yu3) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yu3 yu3Var = new yu3(this.w0, this.x0, this.y0, continuation);
        yu3Var.Y = obj;
        return yu3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            xu3 xu3Var = new xu3(this.Z, this.w0, (rj5) this.Y, this.x0, this.y0, null);
            this.X = 1;
            if (n1g.f(xu3Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
