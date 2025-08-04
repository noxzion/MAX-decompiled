package defpackage;

import ru.ok.android.externcalls.sdk.audio.Logger;

/* loaded from: classes.dex */
public final class yn1 implements Logger {
    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public final void d(String str, String str2) {
        udd.q(str, str2);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public final void e(String str, String str2, Throwable th) {
        udd.s(str, str2, th);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public final void i(String str, String str2) {
        udd.H(str, str2, null);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public final void v(String str, String str2) {
        udd.P(str, str2, new Object[0]);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public final void w(String str, String str2) {
        udd.T(str, str2, new Object[0]);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public final void d(String str, String str2, Throwable th) {
        udd.o(str, str2, th);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public final void e(String str, String str2) {
        udd.s(str, str2, null);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public final void i(String str, String str2, Throwable th) {
        udd.H(str, str2, null);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public final void v(String str, String str2, Throwable th) {
        fn6 fn6Var = udd.e;
        if (fn6Var != null) {
            tn7 tn7Var = tn7.o;
            if (str2 == null) {
                str2 = "";
            }
            fn6Var.a(tn7Var, str, str2, (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : th);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public final void w(String str, String str2, Throwable th) {
        udd.S(str, str2, th);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public final void w(String str, Throwable th) {
        udd.T(str, th.getMessage(), new Object[0]);
    }
}
