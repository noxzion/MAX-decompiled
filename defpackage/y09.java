package defpackage;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class y09 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessagesListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y09(Continuation continuation, MessagesListWidget messagesListWidget) {
        super(2, continuation);
        this.Y = messagesListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        y09 y09Var = (y09) n((hx8) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        y09Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        y09 y09Var = new y09(continuation, this.Y);
        y09Var.X = obj;
        return y09Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        hx8 hx8Var = (hx8) this.X;
        boolean zF = hhd.f(hx8Var, gx8.a);
        MessagesListWidget messagesListWidget = this.Y;
        if (zF) {
            k77[] k77VarArr = MessagesListWidget.b1;
            messagesListWidget.q0().x0(messagesListWidget.E0.j() - 1);
        } else if (hhd.f(hx8Var, dx8.a)) {
            k77[] k77VarArr2 = MessagesListWidget.b1;
            x99 x99VarA = messagesListWidget.t0().A();
            x99VarA.getClass();
            x99VarA.f.m(null, new r99());
        } else if (hx8Var instanceof fx8) {
            k77[] k77VarArr3 = MessagesListWidget.b1;
            x99 x99VarA2 = messagesListWidget.t0().A();
            int i = ((fx8) hx8Var).a;
            List listS0 = o23.s0(((r99) x99VarA2.f.getValue()).a);
            boolean zIsEmpty = listS0.isEmpty();
            grd grdVar = x99VarA2.f;
            if (zIsEmpty) {
                grdVar.m(null, new r99());
            } else {
                x99VarA2.d.invoke(listS0, Integer.valueOf(i));
                grdVar.m(null, new r99());
            }
        } else {
            if (!(hx8Var instanceof ex8)) {
                throw new NoWhenBranchMatchedException();
            }
            ww4 ww4Var = messagesListWidget.Z0;
            if (ww4Var != null) {
                ww4Var.q = true;
            }
        }
        return jue.a;
    }
}
