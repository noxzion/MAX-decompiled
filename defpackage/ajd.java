package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ajd extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ bjd Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajd(bjd bjdVar, Continuation continuation) {
        super(2, continuation);
        this.Y = bjdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ajd ajdVar = (ajd) n((ez) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ajdVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ajd ajdVar = new ajd(this.Y, continuation);
        ajdVar.X = obj;
        return ajdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        bjd.x(this.Y, (ez) this.X);
        return jue.a;
    }
}
