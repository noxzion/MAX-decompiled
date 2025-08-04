package defpackage;

import kotlin.coroutines.Continuation;
import one.me.startconversation.StartConversationScreen;

/* loaded from: classes2.dex */
public final class wpd extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ StartConversationScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wpd(StartConversationScreen startConversationScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = startConversationScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        wpd wpdVar = (wpd) n((a34) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        wpdVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wpd wpdVar = new wpd(this.Y, continuation);
        wpdVar.X = obj;
        return wpdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        mpd.c.R1((a34) this.X);
        return jue.a;
    }
}
