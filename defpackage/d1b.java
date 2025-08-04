package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d1b extends l5e implements i26 {
    public final /* synthetic */ s16 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1b(nya nyaVar, Continuation continuation) {
        super(2, continuation);
        this.X = nyaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        d1b d1bVar = (d1b) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        d1bVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new d1b((nya) this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.X.invoke();
        return jue.a;
    }
}
