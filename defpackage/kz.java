package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kz extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ lz Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz(lz lzVar, Continuation continuation) {
        super(2, continuation);
        this.Y = lzVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kz kzVar = (kz) n((nyb) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kzVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kz kzVar = new kz(this.Y, continuation);
        kzVar.X = obj;
        return kzVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        nyb nybVar = (nyb) this.X;
        lz lzVar = this.Y;
        lzVar.e.m(null, lzVar.a(nybVar));
        return jue.a;
    }
}
