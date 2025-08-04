package defpackage;

import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gi9 extends l5e implements i26 {
    public final /* synthetic */ Intent X;
    public final /* synthetic */ ii9 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi9(Intent intent, ii9 ii9Var, Continuation continuation) {
        super(2, continuation);
        this.X = intent;
        this.Y = ii9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gi9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gi9(this.X, this.Y, continuation);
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
        String absolutePath = ((mg5) this.Y.b.getValue()).q(this.Y.k).getAbsolutePath();
        ii9 ii9Var = this.Y;
        ii9Var.getClass();
        xs7.E(ii9Var.f, null, null, new fi9(absolutePath, rect, ii9Var, rectF, 1, null), 3);
        return jueVar;
    }
}
