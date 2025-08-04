package defpackage;

import android.text.style.ClickableSpan;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class zn8 implements of7 {
    public final /* synthetic */ qn8 a;
    public final /* synthetic */ ao8 b;

    public zn8(qn8 qn8Var, ao8 ao8Var) {
        this.a = qn8Var;
        this.b = ao8Var;
    }

    @Override // defpackage.of7
    public final void a(fp8 fp8Var) {
        long j = this.b.N0;
        k09 k09Var = (k09) this.a;
        k09Var.getClass();
        k77[] k77VarArr = MessagesListWidget.b1;
        MessagesListWidget messagesListWidget = k09Var.a;
        if (messagesListWidget.t0().A().d()) {
            messagesListWidget.t0().A().e(j);
            return;
        }
        if (f09.$EnumSwitchMapping$2[fp8Var.c.ordinal()] == 1) {
            long j2 = fp8Var.a;
            if (j2 <= 0) {
                messagesListWidget.t0().D(fp8Var.b);
            } else {
                messagesListWidget.t0().E(j2);
            }
        }
    }

    @Override // defpackage.of7
    public final void c(String str, sf7 sf7Var, ClickableSpan clickableSpan) {
        long j = this.b.N0;
        k09 k09Var = (k09) this.a;
        k09Var.getClass();
        k77[] k77VarArr = MessagesListWidget.b1;
        MessagesListWidget messagesListWidget = k09Var.a;
        if (messagesListWidget.t0().A().d()) {
            messagesListWidget.t0().A().e(j);
            return;
        }
        int iOrdinal = sf7Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 2) {
                nx8 nx8VarR0 = messagesListWidget.r0();
                nx8VarR0.getClass();
                taf.o(nx8VarR0.x0, new jx8(str));
                return;
            }
            if (iOrdinal == 4) {
                messagesListWidget.t0().D(str);
                return;
            } else if (iOrdinal != 6) {
                return;
            }
        }
        messagesListWidget.t0().C(str);
    }
}
