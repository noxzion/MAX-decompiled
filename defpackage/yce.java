package defpackage;

import android.content.Context;
import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yce extends l5e implements i26 {
    public final /* synthetic */ View X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yce(View view, Continuation continuation) {
        super(2, continuation);
        this.X = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        yce yceVar = (yce) n((rj5) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        yceVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new yce(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        View view = this.X;
        if (view.isInEditMode()) {
            db4 db4Var = db4.e0;
        } else {
            Context context = view.getContext();
            r7e r7eVar = wce.a0;
            fja.E(context);
        }
        return jue.a;
    }
}
