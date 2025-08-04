package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fi9 extends l5e implements i26 {
    public final /* synthetic */ String X;
    public final /* synthetic */ Rect Y;
    public final /* synthetic */ ii9 Z;
    public final /* synthetic */ RectF w0;
    public final /* synthetic */ int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi9(String str, Rect rect, ii9 ii9Var, RectF rectF, int i, Continuation continuation) {
        super(2, continuation);
        this.X = str;
        this.Y = rect;
        this.Z = ii9Var;
        this.w0 = rectF;
        this.x0 = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        fi9 fi9Var = (fi9) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        fi9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fi9(this.X, this.Y, this.Z, this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ii9 ii9Var = this.Z;
        xzc xzcVar = (xzc) ii9Var.d.getValue();
        String str = this.X;
        ii9Var.i.m(null, new fc0(xs7.i(str, this.Y, xzcVar), str, xs7.g(this.w0), this.x0));
        return jue.a;
    }
}
