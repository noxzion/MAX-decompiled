package defpackage;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class xq6 {
    public static final /* synthetic */ int c = 0;
    public final t97 a;
    public final t97 b;

    public xq6(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
    }

    public final void a(String str, wq6 wq6Var) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(null)) {
            b(wq6Var);
        } else {
            ((n3a) ((pae) this.b.getValue())).b().mo16dispatch(bw4.a, new wc3(this, str, wq6Var));
        }
    }

    public final void b(wq6 wq6Var) {
        if (wq6Var != null) {
            c(new tq6(wq6Var, 0));
        }
    }

    public final void c(Runnable runnable) {
        ((n3a) ((pae) this.b.getValue())).c().getImmediate().mo16dispatch(bw4.a, runnable);
    }
}
