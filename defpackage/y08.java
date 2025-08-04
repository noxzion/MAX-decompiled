package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.MediaBarWidget;
import one.me.chatscreen.mediabar.partialmediaaccess.PartialMediaAccessWidget;

/* loaded from: classes.dex */
public final class y08 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaBarWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y08(Continuation continuation, MediaBarWidget mediaBarWidget) {
        super(2, continuation);
        this.Y = mediaBarWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        y08 y08Var = (y08) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        y08Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        y08 y08Var = new y08(continuation, this.Y);
        y08Var.X = obj;
        return y08Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean zBooleanValue = ((Boolean) this.X).booleanValue();
        MediaBarWidget mediaBarWidget = this.Y;
        if (zBooleanValue) {
            k77[] k77VarArr = MediaBarWidget.h1;
            mediaBarWidget.getClass();
            ax2 ax2Var = (ax2) mediaBarWidget.E0.T0(mediaBarWidget, MediaBarWidget.h1[8]);
            if (!hhd.f(ax2Var.b(), "partial_media_access_widget")) {
                vgc vgcVar = new vgc(new PartialMediaAccessWidget(null, 1, null), null, null, null, false, -1);
                vgcVar.d("partial_media_access_widget");
                ax2Var.a.R(vgcVar);
            }
        } else {
            k77[] k77VarArr2 = MediaBarWidget.h1;
            mediaBarWidget.getClass();
            ax2 ax2Var2 = (ax2) mediaBarWidget.E0.T0(mediaBarWidget, MediaBarWidget.h1[8]);
            ax2Var2.a.P(hw4.a, null);
        }
        MediaBarWidget.n0(mediaBarWidget);
        return jue.a;
    }
}
