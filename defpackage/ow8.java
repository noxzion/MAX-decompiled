package defpackage;

import android.text.Layout;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ow8 extends l5e implements i26 {
    public final /* synthetic */ s97 X;
    public final /* synthetic */ t97 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow8(s97 s97Var, r7e r7eVar, Continuation continuation) {
        super(2, continuation);
        this.X = s97Var;
        this.Y = r7eVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ow8 ow8Var = (ow8) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ow8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ow8(this.X, (r7e) this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.X.a.b((Layout) this.Y.getValue());
        return jue.a;
    }
}
