package defpackage;

import android.view.ViewGroup;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;

/* loaded from: classes.dex */
public final class qf2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatMediaViewerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf2(Continuation continuation, ChatMediaViewerScreen chatMediaViewerScreen) {
        super(2, continuation);
        this.Y = chatMediaViewerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        qf2 qf2Var = (qf2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        qf2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qf2 qf2Var = new qf2(continuation, this.Y);
        qf2Var.X = obj;
        return qf2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        sf8 sf8Var;
        wx3.H(obj);
        if (((Boolean) this.X).booleanValue()) {
            ChatMediaViewerScreen chatMediaViewerScreen = this.Y;
            qod qodVar = chatMediaViewerScreen.M0;
            if (qodVar != null) {
                qodVar.cancel((CancellationException) null);
            }
            chatMediaViewerScreen.y0().a((yf2) chatMediaViewerScreen.B0().W0.a.getValue());
            sf8 sf8Var2 = chatMediaViewerScreen.E0;
            if (sf8Var2 != null) {
                ek8.d((ViewGroup) sf8Var2.b, sf8Var2.a(), -1);
            }
            if (chatMediaViewerScreen.y0().getVisibility() == 0 && (sf8Var = chatMediaViewerScreen.E0) != null) {
                sf8Var.c(true);
            }
            chatMediaViewerScreen.D0();
            chatMediaViewerScreen.B0().b1.g(Boolean.FALSE);
        }
        return jue.a;
    }
}
