package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class ny {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final t97 h;

    public ny(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8) {
        this.a = t97Var2;
        this.b = t97Var;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = t97Var6;
        this.f = t97Var5;
        this.g = t97Var7;
        this.h = t97Var8;
    }

    public static Object b(ny nyVar, vo8 vo8Var, boolean z, Long l, int i, er3 er3Var, int i2) {
        boolean z2 = (i2 & 2) != 0 ? false : z;
        if ((i2 & 4) != 0) {
            l = null;
        }
        return xs7.U(((n3a) ((pae) nyVar.d.getValue())).b(), new my(nyVar, vo8Var, (i2 & 8) != 0 ? 0 : i, l, z2, null), er3Var);
    }

    public final Context a() {
        return (Context) this.f.getValue();
    }
}
