package defpackage;

import android.graphics.RectF;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cab extends l5e implements i26 {
    public int X;
    public final /* synthetic */ hab Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ RectF w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cab(hab habVar, String str, RectF rectF, Continuation continuation) {
        super(2, continuation);
        this.Y = habVar;
        this.Z = str;
        this.w0 = rectF;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((cab) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new cab(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            bs4 bs4Var = this.Y.b;
            this.X = 1;
            if (bs4Var.h(this.Z, this.w0, this) == pu3Var) {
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
