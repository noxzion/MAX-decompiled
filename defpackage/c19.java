package defpackage;

import android.os.Build;
import android.widget.FrameLayout;
import java.io.IOException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class c19 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessagesListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c19(Continuation continuation, MessagesListWidget messagesListWidget) {
        super(2, continuation);
        this.Y = messagesListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws InterruptedException, IOException {
        c19 c19Var = (c19) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        c19Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        c19 c19Var = new c19(continuation, this.Y);
        c19Var.X = obj;
        return c19Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) throws InterruptedException, IOException {
        rkc rkcVar;
        wx3.H(obj);
        uw4 uw4Var = (uw4) this.X;
        k77[] k77VarArr = MessagesListWidget.b1;
        MessagesListWidget messagesListWidget = this.Y;
        messagesListWidget.m0().removeAllViews();
        if (uw4Var instanceof rw4) {
            bp0 bp0Var = new bp0(messagesListWidget.getContext());
            bp0Var.setState((rw4) uw4Var);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 17);
            int iX = a24.X(32 * dh4.c().getDisplayMetrics().density);
            layoutParams.setMargins(iX, iX, iX, iX);
            bp0Var.setLayoutParams(layoutParams);
            rkcVar = bp0Var;
        } else if (uw4Var instanceof sw4) {
            gg4 gg4Var = new gg4(messagesListWidget.getContext());
            oh2 oh2Var = new oh2(4, messagesListWidget);
            gg4Var.b.setText(c7a.M);
            gg4Var.c.setText(c7a.L);
            ktd ktdVar = ((sw4) uw4Var).a;
            if (ktdVar != null) {
                gg4Var.o.a(ktdVar, a24.X(144 * dh4.c().getDisplayMetrics().density));
            }
            gg4Var.a = oh2Var;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a24.X(262 * dh4.c().getDisplayMetrics().density), -2, 17);
            int iX2 = a24.X(12 * dh4.c().getDisplayMetrics().density);
            layoutParams2.setMargins(iX2, iX2, iX2, iX2);
            gg4Var.setLayoutParams(layoutParams2);
            boolean z = js.u(gg4Var.getContext()).b;
            rkcVar = gg4Var;
            if (z) {
                rkcVar = gg4Var;
                if (Build.VERSION.SDK_INT >= 30) {
                    messagesListWidget.Z0 = new ww4(gg4Var, messagesListWidget.requireView());
                    rkcVar = gg4Var;
                }
            }
        } else if (uw4Var instanceof tw4) {
            rkc rkcVar2 = new rkc(messagesListWidget.getContext());
            rkcVar2.setState((tw4) uw4Var);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 17);
            int iX3 = a24.X(32 * dh4.c().getDisplayMetrics().density);
            layoutParams3.setMargins(iX3, iX3, iX3, iX3);
            rkcVar2.setLayoutParams(layoutParams3);
            rkcVar = rkcVar2;
            if (js.u(messagesListWidget.getContext()).b) {
                rkcVar = rkcVar2;
                if (Build.VERSION.SDK_INT >= 30) {
                    messagesListWidget.Z0 = new ww4(rkcVar2, messagesListWidget.requireView());
                    rkcVar = rkcVar2;
                }
            }
        } else {
            if (uw4Var != null) {
                throw new NoWhenBranchMatchedException();
            }
            rkcVar = null;
        }
        if (rkcVar != null) {
            afa.a(rkcVar, new qzf(7));
            messagesListWidget.m0().addView(rkcVar);
        }
        return jue.a;
    }
}
