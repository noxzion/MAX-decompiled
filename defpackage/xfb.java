package defpackage;

import android.content.Intent;
import android.graphics.RectF;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xfb extends l5e implements i26 {
    public final /* synthetic */ Intent X;
    public final /* synthetic */ fgb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xfb(Intent intent, fgb fgbVar, Continuation continuation) {
        super(2, continuation);
        this.X = intent;
        this.Y = fgbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xfb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xfb(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        RectF rectF = (RectF) this.X.getParcelableExtra("ru.ok.tamtam.extra.CROPPED_RECT");
        jue jueVar = jue.a;
        if (rectF == null) {
            return jueVar;
        }
        k77[] k77VarArr = fgb.X0;
        fgb fgbVar = this.Y;
        String absolutePath = ((mg5) fgbVar.A0.getValue()).q((String) fgbVar.U0.get()).getAbsolutePath();
        xs7.E(fgbVar.a, ((n3a) fgbVar.u()).b(), null, new wfb(fgbVar, absolutePath, rectF, null), 2);
        return jueVar;
    }
}
