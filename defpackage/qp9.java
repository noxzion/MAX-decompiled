package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class qp9 {
    public final w6a a;
    public final nj4 b;
    public final nj4 c;
    public final nj4 d;

    public qp9(w6a w6aVar, nj4 nj4Var, nj4 nj4Var2, nj4 nj4Var3) {
        this.a = w6aVar;
        this.b = nj4Var;
        this.c = nj4Var2;
        this.d = nj4Var3;
    }

    public final ns8 a(Context context, xm8 xm8Var, i22 i22Var) {
        vo8 vo8Var = xm8Var.a;
        String strF = vo8Var.w0;
        boolean zV = vo8Var.v();
        nj4 nj4Var = this.c;
        if (zV) {
            nj4 nj4Var2 = this.b;
            strF = dhe.k(context, this.a, (di3) nj4Var2.get(), i22Var.G(), xm8Var.a, ((di3) nj4Var2.get()).i(vo8Var.Y, true), true, true, ((lqc) ((f03) nj4Var.get())).s()).toString();
        } else if (strF == null || strF.length() == 0) {
            strF = ((dhe) this.d.get()).f(context, this.a, xm8Var.a, true, false, true, false, ((lqc) ((f03) nj4Var.get())).s(), true);
        } else {
            this.a.getClass();
            vo8Var.B();
        }
        if (vo8Var.o()) {
            strF = context.getString(avb.tt_forwarded_message_patten, strF);
        }
        if (strF == null) {
            strF = "";
        }
        return new ns8(strF, true, 0);
    }
}
