package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class lfb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ fgb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lfb(fgb fgbVar, Continuation continuation) {
        super(2, continuation);
        this.Y = fgbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        lfb lfbVar = (lfb) n((g5b) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        lfbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        lfb lfbVar = new lfb(this.Y, continuation);
        lfbVar.X = obj;
        return lfbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        g5b g5bVar = (g5b) this.X;
        fgb fgbVar = this.Y;
        fgbVar.R0.setValue(g5bVar.a);
        fgbVar.N0.setValue(g5bVar.b);
        fgbVar.P0.setValue(g5bVar.c);
        return jue.a;
    }
}
