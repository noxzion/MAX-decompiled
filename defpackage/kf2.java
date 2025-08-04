package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;

/* loaded from: classes.dex */
public final class kf2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatMediaViewerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf2(Continuation continuation, ChatMediaViewerScreen chatMediaViewerScreen) {
        super(2, continuation);
        this.Y = chatMediaViewerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kf2 kf2Var = (kf2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kf2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kf2 kf2Var = new kf2(continuation, this.Y);
        kf2Var.X = obj;
        return kf2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ag2 ag2Var = (ag2) this.X;
        ChatMediaViewerScreen chatMediaViewerScreen = this.Y;
        int iJ = chatMediaViewerScreen.H0.j();
        List list = ag2Var.a;
        rf2 rf2Var = new rf2(chatMediaViewerScreen, iJ, ag2Var);
        sd2 sd2Var = chatMediaViewerScreen.H0;
        sd2Var.getClass();
        sd2Var.C0.b(list, new tg0(1, rf2Var));
        return jue.a;
    }
}
