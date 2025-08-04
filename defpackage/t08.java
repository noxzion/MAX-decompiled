package defpackage;

import android.content.res.Resources;
import android.view.ViewGroup;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.MediaBarWidget;

/* loaded from: classes.dex */
public final class t08 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaBarWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t08(Continuation continuation, MediaBarWidget mediaBarWidget) {
        super(2, continuation);
        this.Y = mediaBarWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        t08 t08Var = (t08) n((e56) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        t08Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        t08 t08Var = new t08(continuation, this.Y);
        t08Var.X = obj;
        return t08Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Resources.NotFoundException {
        wx3.H(obj);
        e56 e56Var = (e56) this.X;
        if (!(e56Var instanceof y46)) {
            boolean z = e56Var instanceof z46;
            MediaBarWidget mediaBarWidget = this.Y;
            if (z) {
                k77[] k77VarArr = MediaBarWidget.h1;
                i08 i08VarA0 = mediaBarWidget.A0();
                i08VarA0.B0.m(null, ((z46) e56Var).a);
            } else if (e56Var instanceof a56) {
                a56 a56Var = (a56) e56Var;
                tk7 tk7VarN = kjd.N(a56Var.c);
                k77[] k77VarArr2 = MediaBarWidget.h1;
                mediaBarWidget.B0(tk7VarN, a56Var.a, a56Var.b);
            } else if (e56Var instanceof c56) {
                k77[] k77VarArr3 = MediaBarWidget.h1;
                lt1 lt1VarR0 = mediaBarWidget.r0();
                int i = ((c56) e56Var).a;
                lt1VarR0.w0 = i;
                lt1VarR0.x0 = i;
                ViewGroup.LayoutParams layoutParams = lt1VarR0.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.width = i;
                layoutParams.height = i;
                lt1VarR0.setLayoutParams(layoutParams);
            } else if (e56Var instanceof d56) {
                mediaBarWidget.I0 = ((d56) e56Var).a;
                MediaBarWidget.n0(mediaBarWidget);
            } else {
                if (!(e56Var instanceof b56)) {
                    throw new NoWhenBranchMatchedException();
                }
                MediaBarWidget.m0(mediaBarWidget, ((b56) e56Var).a);
            }
        }
        return jue.a;
    }
}
