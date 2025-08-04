package defpackage;

import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dp2 extends l5e implements i26 {
    public final /* synthetic */ Intent X;
    public final /* synthetic */ gp2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp2(Intent intent, gp2 gp2Var, Continuation continuation) {
        super(2, continuation);
        this.X = intent;
        this.Y = gp2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dp2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dp2(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Rect rect;
        wx3.H(obj);
        RectF rectF = (RectF) this.X.getParcelableExtra("ru.ok.tamtam.extra.CROPPED_RECT");
        jue jueVar = jue.a;
        if (rectF == null || (rect = (Rect) this.X.getParcelableExtra("ru.ok.tamtam.extra.CROPPED_ABSOLUTE")) == null) {
            return jueVar;
        }
        gp2 gp2Var = this.Y;
        k77[] k77VarArr = gp2.M0;
        this.Y.r(((mg5) gp2Var.w0.getValue()).q(this.Y.J0).getAbsolutePath(), rectF, rect);
        return jueVar;
    }
}
