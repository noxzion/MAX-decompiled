package defpackage;

import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chats.forward.ForwardPickerScreen;

/* loaded from: classes.dex */
public final class hw5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ForwardPickerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw5(Continuation continuation, ForwardPickerScreen forwardPickerScreen) {
        super(2, continuation);
        this.Y = forwardPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hw5 hw5Var = (hw5) n((uv5) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hw5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hw5 hw5Var = new hw5(continuation, this.Y);
        hw5Var.X = obj;
        return hw5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        tt6 tt6Var;
        wx3.H(obj);
        uv5 uv5Var = (uv5) this.X;
        if (uv5Var instanceof qv5) {
            qv5 qv5Var = (qv5) uv5Var;
            Long l = qv5Var.a;
            if (l != null) {
                long jLongValue = l.longValue();
                kv5 kv5Var = kv5.c;
                Boolean boolValueOf = Boolean.valueOf(qv5Var.d);
                kv5Var.P1().d();
                d34 d34VarP1 = kv5Var.P1();
                mn mnVar = new mn(12);
                mnVar.b = ":chats";
                mnVar.T(Long.valueOf(jLongValue), "id");
                mnVar.T("local", "type");
                mnVar.T(Boolean.TRUE, "from_forward");
                Set set = qv5Var.b;
                if (set != null) {
                    mnVar.T(o23.c0(set, ",", null, null, null, 62), "forward_msg_ids");
                }
                Long l2 = qv5Var.c;
                if (l2 != null) {
                    mnVar.T(Long.valueOf(l2.longValue()), "forward_attach_id");
                }
                mnVar.T(boolValueOf, "is_forward_attach");
                d34VarP1.c(mnVar.u(), null);
            } else {
                kv5.c.P1().d();
            }
            gv5 gv5Var = qv5Var.e;
            if (gv5Var != null && (tt6Var = (tt6) dv5.a.getAccessor().e()) != null) {
                tt6Var.f(gv5Var.a, gv5Var.b);
            }
        } else {
            boolean z = uv5Var instanceof tv5;
            ForwardPickerScreen forwardPickerScreen = this.Y;
            if (z) {
                forwardPickerScreen.C0 = new wv5(forwardPickerScreen, 4);
            } else if (uv5Var instanceof sv5) {
                k77[] k77VarArr = ForwardPickerScreen.M0;
                forwardPickerScreen.B0(true);
            } else {
                if (!(uv5Var instanceof rv5)) {
                    throw new NoWhenBranchMatchedException();
                }
                k77[] k77VarArr2 = ForwardPickerScreen.M0;
                forwardPickerScreen.B0(false);
                wra wraVarU0 = forwardPickerScreen.u0();
                wraVarU0.c.d();
                wraVarU0.Y.m(null, qw4.a);
            }
        }
        return jue.a;
    }
}
