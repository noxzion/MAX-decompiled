package defpackage;

import java.util.Collections;
import one.me.messages.list.loader.MessageModel;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final /* synthetic */ class yn8 implements u16 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ qn8 b;
    public final /* synthetic */ ao8 c;

    public /* synthetic */ yn8(qn8 qn8Var, ao8 ao8Var) {
        this.b = qn8Var;
        this.c = ao8Var;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        tt6 tt6Var;
        yyb yybVar;
        jue jueVar = jue.a;
        qn8 qn8Var = this.b;
        ao8 ao8Var = this.c;
        switch (this.a) {
            case 0:
                ao8Var.L(qn8Var, (String) obj);
                break;
            default:
                ryb rybVar = (ryb) obj;
                long j = ao8Var.N0;
                k77[] k77VarArr = MessagesListWidget.b1;
                MessagesListWidget messagesListWidget = ((k09) qn8Var).a;
                MessageModel messageModelE = ((tw8) messagesListWidget.t0().s1.getValue()).e(j);
                ryb rybVar2 = null;
                d0c d0cVar = messageModelE == null ? null : new d0c(rybVar, messageModelE.a, messageModelE.b, messageModelE.E0);
                if (d0cVar != null) {
                    messagesListWidget.p0().q().l(d0cVar);
                    yr8 yr8Var = d0cVar.d;
                    if (yr8Var != null && (yybVar = yr8Var.c) != null) {
                        rybVar2 = yybVar.b;
                    }
                    if (!hhd.f(rybVar2, rybVar) && (tt6Var = (tt6) xv8.a.getAccessor().e()) != null) {
                        tt6Var.f(Collections.singleton(new st6(qt6.X, 1)), mnc.CHAT);
                        break;
                    }
                }
                break;
        }
        return jueVar;
    }

    public /* synthetic */ yn8(ao8 ao8Var, qn8 qn8Var) {
        this.c = ao8Var;
        this.b = qn8Var;
    }
}
