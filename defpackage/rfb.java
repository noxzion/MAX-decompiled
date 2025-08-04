package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rfb extends l5e implements i26 {
    public final /* synthetic */ fgb X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rfb(fgb fgbVar, long j, Continuation continuation) {
        super(2, continuation);
        this.X = fgbVar;
        this.Y = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        rfb rfbVar = (rfb) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        rfbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rfb(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        fgb fgbVar = this.X;
        y8c.a((y8c) fgbVar.o.getValue(), this.Y);
        taf.o(fgbVar.F0, xdb.b);
        return jue.a;
    }
}
