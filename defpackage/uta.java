package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class uta extends l5e implements i26 {
    public final /* synthetic */ wta X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uta(wta wtaVar, String str, Continuation continuation) {
        super(2, continuation);
        this.X = wtaVar;
        this.Y = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        uta utaVar = (uta) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        utaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new uta(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ((mc9) this.X.c.g.getValue()).setValue(this.Y);
        return jue.a;
    }
}
