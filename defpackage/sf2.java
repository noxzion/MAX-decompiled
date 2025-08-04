package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;

/* loaded from: classes.dex */
public final class sf2 extends l5e implements i26 {
    public /* synthetic */ long X;
    public final /* synthetic */ ChatMediaViewerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf2(Continuation continuation, ChatMediaViewerScreen chatMediaViewerScreen) {
        super(2, continuation);
        this.Y = chatMediaViewerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sf2) n(new zp4(((zp4) obj).a), (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        sf2 sf2Var = new sf2(continuation, this.Y);
        sf2Var.X = ((zp4) obj).a;
        return sf2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        long j = this.X;
        ChatMediaViewerScreen chatMediaViewerScreen = this.Y;
        boolean z = chatMediaViewerScreen.L0;
        jue jueVar = jue.a;
        if (z) {
            return jueVar;
        }
        cw6 cw6VarY0 = chatMediaViewerScreen.y0();
        long jE = zp4.e(j);
        k7f k7fVarZ0 = chatMediaViewerScreen.z0();
        cw6VarY0.c(jE, k7fVarZ0.Z != null ? k7fVarZ0.o.e0() : 0L, chatMediaViewerScreen.z0().G0());
        return jueVar;
    }
}
