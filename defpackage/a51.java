package defpackage;

/* loaded from: classes.dex */
public final class a51 implements xwb {
    @Override // defpackage.xwb
    public final void log(String str, String str2) {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "CallsSdk", me4.j("[", str, "] ", str2), null);
        }
    }

    @Override // defpackage.xwb
    public final void logException(String str, String str2, Throwable th) {
        udd.u("CallsSdk", th, "[%s] %s", str, str2);
    }
}
