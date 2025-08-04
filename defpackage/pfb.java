package defpackage;

import java.util.Collections;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pfb extends l5e implements i26 {
    public final /* synthetic */ fgb X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pfb(fgb fgbVar, long j, Continuation continuation) {
        super(2, continuation);
        this.X = fgbVar;
        this.Y = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pfb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new pfb(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        fgb fgbVar = this.X;
        oec oecVar = (oec) fgbVar.Z.getValue();
        oecVar.getClass();
        ioa ioaVar = (ioa) o23.X(oecVar.f(Collections.singletonList(Long.valueOf(this.Y))));
        jue jueVar = jue.a;
        if (ioaVar != null) {
            taf.o(fgbVar.F0, new ndb(ioaVar.o));
        }
        return jueVar;
    }
}
