package defpackage;

import java.util.HashSet;

/* loaded from: classes.dex */
public final class m0 implements o3e {
    public final /* synthetic */ gn4 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ n0 f;

    public m0(n0 n0Var, xwa xwaVar, String str, Object obj, Object obj2, int i) {
        this.f = n0Var;
        this.a = xwaVar;
        this.b = str;
        this.c = obj;
        this.d = obj2;
        this.e = i;
    }

    @Override // defpackage.o3e
    public final Object get() {
        sr6 sr6Var;
        n0 n0Var = this.f;
        gn4 gn4Var = this.a;
        String str = this.b;
        Object obj = this.c;
        Object obj2 = this.d;
        int i = this.e;
        ywa ywaVar = (ywa) n0Var;
        ywaVar.getClass();
        tr6 tr6Var = (tr6) obj;
        fr6 fr6Var = ywaVar.p;
        int iT = hr1.t(i);
        if (iT == 0) {
            sr6Var = sr6.FULL_FETCH;
        } else if (iT == 1) {
            sr6Var = sr6.DISK_CACHE;
        } else {
            if (iT != 2) {
                StringBuilder sb = new StringBuilder("Cache level");
                sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "BITMAP_MEMORY_CACHE" : "DISK_CACHE" : "FULL_FETCH");
                sb.append("is not supported. ");
                throw new RuntimeException(sb.toString());
            }
            sr6Var = sr6.BITMAP_MEMORY_CACHE;
        }
        sr6 sr6Var2 = sr6Var;
        xw5 xw5Var = null;
        if (gn4Var instanceof xwa) {
            xwa xwaVar = (xwa) gn4Var;
            synchronized (xwaVar) {
                HashSet hashSet = xwaVar.G;
                if (hashSet != null) {
                    xw5Var = new xw5(hashSet);
                }
            }
        }
        return fr6Var.b(tr6Var, obj2, sr6Var2, xw5Var, str);
    }

    public final String toString() {
        jg8 jg8VarX = at7.X(this);
        jg8VarX.h(this.c.toString(), "request");
        return jg8VarX.toString();
    }
}
