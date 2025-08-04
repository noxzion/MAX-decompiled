package defpackage;

import kotlin.coroutines.Continuation;
import one.me.android.OneMeApplication;

/* loaded from: classes.dex */
public final class sy9 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ o4a Y;
    public final /* synthetic */ OneMeApplication Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy9(o4a o4aVar, OneMeApplication oneMeApplication, Continuation continuation) {
        super(2, continuation);
        this.Y = o4aVar;
        this.Z = oneMeApplication;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sy9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new sy9(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            return jue.a;
        }
        wx3.H(obj);
        this.X = 1;
        this.Y.a(this.Z, this);
        return pu3Var;
    }
}
