package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public abstract class pbe {
    public final Context a;
    public final o54 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final t97 h;
    public final r7e i;
    public final r7e j;

    public pbe(Context context, o54 o54Var, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5) {
        this.a = context;
        this.b = o54Var;
        this.c = t97Var;
        this.d = t97Var3;
        this.e = t97Var2;
        this.f = t97Var4;
        this.g = ((m19) t97Var5.getValue()).a;
        ((m19) t97Var5.getValue()).getClass();
        this.h = ((m19) t97Var5.getValue()).b;
        final fp fpVar = (fp) this;
        final int i = 0;
        this.i = new r7e(new s16() { // from class: obe
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        pbe pbeVar = fpVar;
                        return new ae5(pbeVar.a, pbeVar.a(), (h7a) pbeVar.d.getValue(), pbeVar.b);
                    default:
                        pbe pbeVar2 = fpVar;
                        o7a o7aVarA = pbeVar2.a();
                        h7a h7aVar = (h7a) pbeVar2.d.getValue();
                        yt4 yt4Var = (yt4) pbeVar2.c.getValue();
                        return new zt4(pbeVar2.a, o7aVarA, h7aVar, pbeVar2.b, yt4Var);
                }
            }
        });
        final int i2 = 1;
        this.j = new r7e(new s16() { // from class: obe
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        pbe pbeVar = fpVar;
                        return new ae5(pbeVar.a, pbeVar.a(), (h7a) pbeVar.d.getValue(), pbeVar.b);
                    default:
                        pbe pbeVar2 = fpVar;
                        o7a o7aVarA = pbeVar2.a();
                        h7a h7aVar = (h7a) pbeVar2.d.getValue();
                        yt4 yt4Var = (yt4) pbeVar2.c.getValue();
                        return new zt4(pbeVar2.a, o7aVarA, h7aVar, pbeVar2.b, yt4Var);
                }
            }
        });
    }

    public final o7a a() {
        return (o7a) this.e.getValue();
    }

    public abstract boolean b();
}
