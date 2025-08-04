package defpackage;

import com.jakewharton.processphoenix.ProcessPhoenix;

/* loaded from: classes2.dex */
public final class iz2 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;

    public iz2(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
    }

    public final void a() {
        t97 t97Var = this.a;
        String strF = ((zy9) t97Var.getValue()).f();
        t97 t97Var2 = this.b;
        long jS = ((lqc) ((f03) t97Var2.getValue())).s();
        if (strF == null || strF.length() == 0 || jS == -1) {
            return;
        }
        ((jp7) this.c.getValue()).a(false);
        ((lqc) ((f03) t97Var2.getValue())).A(Long.valueOf(jS));
        ((zy9) t97Var.getValue()).h(strF, false);
        udd.q("bp7", "Run onDropCache");
        ProcessPhoenix.b(((l1c) this.d.getValue()).a);
    }
}
