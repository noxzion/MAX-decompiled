package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget;

/* loaded from: classes.dex */
public final class zd1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallOpponentsListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd1(Continuation continuation, CallOpponentsListWidget callOpponentsListWidget) {
        super(2, continuation);
        this.Y = callOpponentsListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        zd1 zd1Var = (zd1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        zd1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zd1 zd1Var = new zd1(continuation, this.Y);
        zd1Var.X = obj;
        return zd1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof wh1) {
            wh1 wh1Var = (wh1) sg9Var;
            k77[] k77VarArr = CallOpponentsListWidget.L0;
            CallOpponentsListWidget callOpponentsListWidget = this.Y;
            callOpponentsListWidget.getClass();
            if (wh1Var instanceof ch1) {
                callOpponentsListWidget.getRouter().B(callOpponentsListWidget);
            } else if (wh1Var instanceof qh1) {
                oc1.c.Z1(((qh1) wh1Var).C, callOpponentsListWidget.getContext().getString(r1a.E1), CallOpponentsListWidget.class.getName());
            } else {
                int i = 0;
                if (wh1Var instanceof gh1) {
                    hhd.q(callOpponentsListWidget.getContext(), ((gh1) wh1Var).C);
                    if (hhd.y()) {
                        String string = callOpponentsListWidget.getContext().getString(ftb.call_link_share_dialog_share_link_copy);
                        hba hbaVar = new hba(callOpponentsListWidget);
                        hbaVar.i(string);
                        hbaVar.d(new bm1(3, null));
                        hbaVar.c(new pba(0, 0, 3));
                        hbaVar.j();
                    }
                } else {
                    boolean z = wh1Var instanceof uh1;
                    t97 t97Var = callOpponentsListWidget.o;
                    if (z) {
                        ((oed) t97Var.getValue()).getClass();
                        oed.b(fh1.a, new mz4((uh1) wh1Var, callOpponentsListWidget, i, 1));
                    } else if (wh1Var instanceof vh1) {
                        ((oed) t97Var.getValue()).getClass();
                        oed.b(fh1.b, new mz4(callOpponentsListWidget, (vh1) wh1Var, i, 2));
                    }
                }
            }
        } else if (sg9Var instanceof a34) {
            oc1.c.R1((a34) sg9Var);
        }
        return jue.a;
    }
}
