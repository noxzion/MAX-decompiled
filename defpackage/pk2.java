package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class pk2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ pj5 Y;
    public final /* synthetic */ boolean Z = false;
    public final /* synthetic */ ChatScreen w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk2(t0c t0cVar, Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = t0cVar;
        this.w0 = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pk2) n((i05) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pk2 pk2Var = new pk2((t0c) this.Y, continuation, this.w0);
        pk2Var.X = obj;
        return pk2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        wx3.H(obj);
        Object objA = ((i05) this.X).a();
        Throwable thA = mcc.a(objA);
        jue jueVar = jue.a;
        if (thA == null) {
            try {
                ChatScreen.t0(this.w0, (it8) objA);
                kccVar = jueVar;
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
            if (!this.Z) {
                wx3.H(kccVar);
            }
        }
        return jueVar;
    }
}
