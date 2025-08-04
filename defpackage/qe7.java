package defpackage;

import android.net.Uri;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qe7 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ef7 Z;
    public final /* synthetic */ Uri w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe7(ef7 ef7Var, Uri uri, Continuation continuation) {
        super(2, continuation);
        this.Z = ef7Var;
        this.w0 = uri;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((qe7) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qe7 qe7Var = new qe7(this.Z, this.w0, continuation);
        qe7Var.Y = obj;
        return qe7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            rj5 rj5Var = (rj5) this.Y;
            this.X = 1;
            if (ef7.a(this.Z, rj5Var, this.w0, this) == pu3Var) {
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
