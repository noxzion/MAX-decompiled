package defpackage;

import android.content.Context;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class yy {
    public final Context a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final t97 h;
    public final t97 i;
    public final t97 j;
    public final t97 k;
    public final t97 l;
    public final t97 m;
    public final s39 n;
    public final b0d o;
    public final t97 p;

    public yy(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8, t97 t97Var9, t97 t97Var10, t97 t97Var11, t97 t97Var12, t97 t97Var13, t97 t97Var14, t97 t97Var15, t97 t97Var16, t97 t97Var17, Context context) {
        this.a = context;
        this.b = t97Var;
        this.c = t97Var5;
        this.d = t97Var6;
        this.e = t97Var7;
        this.f = t97Var4;
        this.g = t97Var8;
        this.h = t97Var9;
        this.i = t97Var10;
        this.j = t97Var11;
        this.k = t97Var14;
        this.l = t97Var15;
        jg8 jg8Var = new jg8(context, t97Var2);
        this.m = t97Var16;
        this.n = new s39(t97Var3, t97Var13, t97Var, t97Var2, t97Var12, jg8Var);
        this.o = new b0d(context, t97Var2, t97Var12, jg8Var);
        this.p = t97Var17;
    }

    public final boolean a(wt7 wt7Var) {
        kb5 kb5Var = (kb5) ((jb5) this.p.getValue());
        kb5Var.getClass();
        long jN = kb5Var.n(PmsKey.f72mediaorder);
        if (jN == 3) {
            if ((wt7Var.a().T0 & 2) != 0) {
                return false;
            }
        } else if (jN == 2) {
            if (wt7Var.a().Z0 != 4) {
                vo8 vo8Var = wt7Var.a().G0;
                if ((vo8Var != null ? vo8Var.Z0 : 0) != 4) {
                    return false;
                }
            }
        } else if (jN != 1) {
            return false;
        }
        return true;
    }
}
