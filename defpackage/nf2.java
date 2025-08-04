package defpackage;

import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;

/* loaded from: classes.dex */
public final class nf2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatMediaViewerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nf2(Continuation continuation, ChatMediaViewerScreen chatMediaViewerScreen) {
        super(2, continuation);
        this.Y = chatMediaViewerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        nf2 nf2Var = (nf2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        nf2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nf2 nf2Var = new nf2(continuation, this.Y);
        nf2Var.X = obj;
        return nf2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        sf8 sf8Var;
        wx3.H(obj);
        j05 j05Var = (j05) this.X;
        k77[] k77VarArr = ChatMediaViewerScreen.O0;
        ChatMediaViewerScreen chatMediaViewerScreen = this.Y;
        chatMediaViewerScreen.getClass();
        if (j05Var instanceof d05) {
            qod qodVar = chatMediaViewerScreen.M0;
            if (qodVar != null) {
                qodVar.cancel((CancellationException) null);
            }
            if (((d05) j05Var).a instanceof i68) {
                chatMediaViewerScreen.y0().a((yf2) chatMediaViewerScreen.B0().W0.a.getValue());
                sf8 sf8Var2 = chatMediaViewerScreen.E0;
                if (sf8Var2 != null) {
                    ek8.d((ViewGroup) sf8Var2.b, sf8Var2.a(), -1);
                }
                if (chatMediaViewerScreen.y0().getVisibility() == 0 && (sf8Var = chatMediaViewerScreen.E0) != null) {
                    sf8Var.c(true);
                }
                k7f k7fVarZ0 = chatMediaViewerScreen.z0();
                if (chatMediaViewerScreen.K0 < 0.0f && k7fVarZ0.e() == 0.0f) {
                    k7fVarZ0.g(1.0f);
                }
                chatMediaViewerScreen.D0();
            } else {
                cw6 cw6VarY0 = chatMediaViewerScreen.y0();
                t97 t97Var = cw6VarY0.A0;
                if (t97Var.a()) {
                    ((mya) t97Var.getValue()).setVisibility(8);
                }
                t97 t97Var2 = cw6VarY0.B0;
                if (t97Var2.a()) {
                    ((ImageView) t97Var2.getValue()).setVisibility(8);
                }
            }
        } else if (!(j05Var instanceof e05)) {
            if (j05Var instanceof b05) {
                b05 b05Var = (b05) j05Var;
                if (b05Var.a != null) {
                    hba hbaVar = new hba(chatMediaViewerScreen);
                    hbaVar.i(chatMediaViewerScreen.getContext().getString(b05Var.a.intValue()));
                    hbaVar.f(new vba(phc.J));
                    hbaVar.j();
                }
                ex9 onBackPressedDispatcher = chatMediaViewerScreen.getOnBackPressedDispatcher();
                if (onBackPressedDispatcher != null) {
                    onBackPressedDispatcher.d();
                }
            } else if (j05Var instanceof c05) {
                c05 c05Var = (c05) j05Var;
                int i = c05Var.a;
                if (i == 5) {
                    sf8 sf8Var3 = chatMediaViewerScreen.E0;
                    if ((sf8Var3 != null ? sf8Var3.a : 0) != i) {
                        chatMediaViewerScreen.C0(c05Var.b);
                    }
                }
                sf8 sf8Var4 = chatMediaViewerScreen.E0;
                if (sf8Var4 != null) {
                    sf8Var4.b(c05Var.a);
                }
            } else if (!(j05Var instanceof f05)) {
                if (!(j05Var instanceof g05)) {
                    throw new NoWhenBranchMatchedException();
                }
                hf2 hf2Var = hf2.c;
                g05 g05Var = (g05) j05Var;
                long j = g05Var.a;
                int iU0 = chatMediaViewerScreen.u0();
                d34 d34VarP1 = hf2Var.P1();
                mn mnVar = new mn(12);
                mnVar.b = ":dialogs/share-media";
                mnVar.T(Long.valueOf(j), "msg_id");
                mnVar.T(Long.valueOf(g05Var.b), "attach_id");
                mnVar.T(g05Var.c, "local_attach_id");
                mnVar.T(Integer.valueOf(g05Var.d.ordinal()), "cause_ordinal");
                mnVar.T(Integer.valueOf(iU0), "snack_bot_margin");
                mnVar.T(Boolean.TRUE, "force_dark");
                d34VarP1.c(mnVar.u(), null);
            }
        }
        return jue.a;
    }
}
