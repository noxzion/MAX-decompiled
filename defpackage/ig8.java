package defpackage;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public final class ig8 {
    public final gg8 a;
    public final String b = getClass().getName();
    public final /* synthetic */ int c;
    public final /* synthetic */ jg8 d;
    public final /* synthetic */ Object e;

    public ig8(gg8 gg8Var, jg8 jg8Var, Object obj, int i) {
        this.c = i;
        this.d = jg8Var;
        this.e = obj;
        this.a = gg8Var;
    }

    public final void a() {
        switch (this.c) {
            case 0:
                String str = (String) this.d.b;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, str, "executeWithDetachableLooper.done, quit loop ...", null);
                }
                ((bf4) this.e).b.quitSafely();
                break;
            default:
                String str2 = (String) this.d.b;
                fn6 fn6Var2 = udd.e;
                if (fn6Var2 != null && fn6Var2.c()) {
                    fn6Var2.d(tn7.X, str2, "executeWithMainLooper.done", null);
                }
                ((CountDownLatch) this.e).countDown();
                break;
        }
    }
}
