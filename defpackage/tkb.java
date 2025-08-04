package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class tkb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ vkb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tkb(Continuation continuation, vkb vkbVar) {
        super(2, continuation);
        this.Y = vkbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        tkb tkbVar = (tkb) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        tkbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        tkb tkbVar = new tkb(continuation, this.Y);
        tkbVar.X = obj;
        return tkbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        vkb.a(this.Y, (ns1) this.X);
        return jue.a;
    }
}
