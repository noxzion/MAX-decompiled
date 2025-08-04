package defpackage;

import kotlin.coroutines.Continuation;
import one.me.pinbars.PinBarsWidget;

/* loaded from: classes2.dex */
public final class dva extends l5e implements i26 {
    public /* synthetic */ float X;
    public final /* synthetic */ PinBarsWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dva(Continuation continuation, PinBarsWidget pinBarsWidget) {
        super(2, continuation);
        this.Y = pinBarsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dva) n(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        dva dvaVar = new dva(continuation, this.Y);
        dvaVar.X = ((Number) obj).floatValue();
        return dvaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        float f = this.X;
        y49 y49Var = this.Y.X;
        jue jueVar = jue.a;
        if (y49Var == null) {
            return jueVar;
        }
        y49Var.setProgress(f);
        return jueVar;
    }
}
