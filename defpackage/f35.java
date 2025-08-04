package defpackage;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes2.dex */
public final class f35 {
    public final t97 a;
    public final r7e b;
    public final r7e c;
    public final r7e d;
    public final r7e e;
    public final r7e f;

    public f35(Context context, final t97 t97Var, final t97 t97Var2) {
        this.a = t97Var;
        this.b = new r7e(new cc3(context, 5));
        this.c = new r7e(new zu4(context, 2, this));
        final int i = 0;
        this.d = new r7e(new s16() { // from class: e35
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        fv0 fv0Var = new fv0();
                        fv0Var.a = (bv0) t97Var2.getValue();
                        fv0Var.c = (mz3) this.c.getValue();
                        fv0Var.d = 2;
                        return fv0Var;
                    case 1:
                        return new abe(((yae) t97Var2.getValue()).e(), (f54) this.b.getValue());
                    default:
                        fv0 fv0Var2 = new fv0();
                        fv0Var2.a = (bv0) t97Var2.getValue();
                        fv0Var2.c = (mz3) this.e.getValue();
                        fv0Var2.d = 2;
                        return fv0Var2;
                }
            }
        });
        final int i2 = 1;
        this.e = new r7e(new s16() { // from class: e35
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        fv0 fv0Var = new fv0();
                        fv0Var.a = (bv0) t97Var.getValue();
                        fv0Var.c = (mz3) this.c.getValue();
                        fv0Var.d = 2;
                        return fv0Var;
                    case 1:
                        return new abe(((yae) t97Var.getValue()).e(), (f54) this.b.getValue());
                    default:
                        fv0 fv0Var2 = new fv0();
                        fv0Var2.a = (bv0) t97Var.getValue();
                        fv0Var2.c = (mz3) this.e.getValue();
                        fv0Var2.d = 2;
                        return fv0Var2;
                }
            }
        });
        final int i3 = 2;
        this.f = new r7e(new s16() { // from class: e35
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        fv0 fv0Var = new fv0();
                        fv0Var.a = (bv0) t97Var2.getValue();
                        fv0Var.c = (mz3) this.c.getValue();
                        fv0Var.d = 2;
                        return fv0Var;
                    case 1:
                        return new abe(((yae) t97Var2.getValue()).e(), (f54) this.b.getValue());
                    default:
                        fv0 fv0Var2 = new fv0();
                        fv0Var2.a = (bv0) t97Var2.getValue();
                        fv0Var2.c = (mz3) this.e.getValue();
                        fv0Var2.d = 2;
                        return fv0Var2;
                }
            }
        });
    }

    public final mz3 a(Uri uri, boolean z) {
        yae yaeVar = (yae) this.a.getValue();
        boolean zD = !yaeVar.c ? false : yaeVar.d(uri.getHost());
        return z ? zD ? (mz3) this.f.getValue() : (mz3) this.d.getValue() : zD ? (mz3) this.e.getValue() : (mz3) this.c.getValue();
    }
}
