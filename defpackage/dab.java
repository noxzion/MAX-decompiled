package defpackage;

import android.content.Intent;
import android.graphics.RectF;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dab extends l5e implements i26 {
    public final /* synthetic */ Intent X;
    public final /* synthetic */ hab Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dab(Intent intent, hab habVar, Continuation continuation) {
        super(2, continuation);
        this.X = intent;
        this.Y = habVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dab) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dab(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        RectF rectF = (RectF) this.X.getParcelableExtra("ru.ok.tamtam.extra.CROPPED_RECT");
        jue jueVar = jue.a;
        if (rectF == null) {
            return jueVar;
        }
        k77[] k77VarArr = hab.E0;
        hab habVar = this.Y;
        String absolutePath = ((mg5) habVar.Y.getValue()).q((String) habVar.D0.get()).getAbsolutePath();
        xs7.E(habVar.a, ((n3a) habVar.q()).b(), null, new cab(habVar, absolutePath, rectF, null), 2);
        return jueVar;
    }
}
