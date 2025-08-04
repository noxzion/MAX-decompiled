package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class va2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ w4 c;

    public /* synthetic */ va2(Context context, w4 w4Var, int i) {
        this.a = i;
        this.b = context;
        this.c = w4Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                w4 w4Var = this.c;
                return new wxc(this.b, w4Var.d(p97.class), w4Var.d(jr0.class), w4Var.d(o4a.class), jp2.g, 20);
            case 1:
                w4 w4Var2 = this.c;
                return new wxc(w4Var2.d(p97.class), w4Var2.d(jr0.class), w4Var2.d(o4a.class), this.b);
            case 2:
                w4 w4Var3 = this.c;
                return new wxc(this.b, w4Var3.d(p97.class), w4Var3.d(jr0.class), w4Var3.d(o4a.class), jp2.g, 20);
            default:
                w4 w4Var4 = this.c;
                return new wxc(w4Var4.d(p97.class), w4Var4.d(jr0.class), w4Var4.d(o4a.class), this.b);
        }
    }
}
