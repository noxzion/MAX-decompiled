package defpackage;

import android.content.Context;
import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zce extends l5e implements i26 {
    public final /* synthetic */ ade X;
    public final /* synthetic */ View Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zce(ade adeVar, View view, Continuation continuation) {
        super(2, continuation);
        this.X = adeVar;
        this.Y = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        zce zceVar = (zce) n((wce) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        zceVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zce(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wce wceVarE;
        wx3.H(obj);
        View view = this.Y;
        if (view.isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context = view.getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context);
        }
        this.X.z(wceVarE);
        return jue.a;
    }
}
