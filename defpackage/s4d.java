package defpackage;

import android.content.Intent;
import android.graphics.RectF;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class s4d extends l5e implements i26 {
    public final /* synthetic */ Intent X;
    public final /* synthetic */ v4d Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4d(Intent intent, v4d v4dVar, Continuation continuation) {
        super(2, continuation);
        this.X = intent;
        this.Y = v4dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((s4d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new s4d(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        RectF rectF = (RectF) this.X.getParcelableExtra("ru.ok.tamtam.extra.CROPPED_RECT");
        jue jueVar = jue.a;
        if (rectF == null) {
            return jueVar;
        }
        k77[] k77VarArr = v4d.K0;
        v4d v4dVar = this.Y;
        String absolutePath = ((mg5) v4dVar.w0.getValue()).q((String) v4dVar.H0.get()).getAbsolutePath();
        xs7.E(v4dVar.a, ((n3a) v4dVar.r()).b(), null, new r4d(rectF, v4dVar, absolutePath, null), 2);
        return jueVar;
    }
}
