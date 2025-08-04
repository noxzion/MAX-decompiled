package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class lrc extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ mrc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lrc(mrc mrcVar, Continuation continuation) {
        super(2, continuation);
        this.Y = mrcVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        lrc lrcVar = (lrc) n((cg6) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        lrcVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        lrc lrcVar = new lrc(this.Y, continuation);
        lrcVar.X = obj;
        return lrcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        long j = ((cg6) this.X).b;
        mrc mrcVar = this.Y;
        mrcVar.getClass();
        orc orcVar = orc.c;
        boolean z = mrcVar.c == s62.c;
        orcVar.getClass();
        taf.o(mrcVar.w0, new a34(":chats?id=" + mrcVar.b + "&type=" + (z ? "local" : "server") + "&message_id=" + j));
        return jue.a;
    }
}
