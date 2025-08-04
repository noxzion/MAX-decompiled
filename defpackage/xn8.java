package defpackage;

import android.view.View;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final /* synthetic */ class xn8 implements View.OnClickListener {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ ao8 b;
    public final /* synthetic */ qn8 c;

    public /* synthetic */ xn8(qn8 qn8Var, ao8 ao8Var) {
        this.c = qn8Var;
        this.b = ao8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        qn8 qn8Var = this.c;
        ao8 ao8Var = this.b;
        switch (this.a) {
            case 0:
                long j = ao8Var.N0;
                k09 k09Var = (k09) qn8Var;
                k09Var.getClass();
                k77[] k77VarArr = MessagesListWidget.b1;
                k09Var.a.v0(j, ao8Var.M0);
                break;
            default:
                ao8Var.L(qn8Var, null);
                break;
        }
    }

    public /* synthetic */ xn8(ao8 ao8Var, qn8 qn8Var) {
        this.b = ao8Var;
        this.c = qn8Var;
    }
}
