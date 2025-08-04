package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class u9e {
    public final Context a;
    public final Object b;
    public volatile int c;
    public List d;
    public final ArrayList e;

    public u9e(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.a = applicationContext;
        this.b = new Object();
        this.c = 1;
        this.e = new ArrayList();
    }

    public final void a(int i) {
        String str;
        List listL;
        if (hr1.b(this.c, i) >= 0) {
            return;
        }
        synchronized (this.b) {
            try {
                int i2 = this.c;
                if (hr1.b(i2, i) >= 0) {
                    return;
                }
                Context context = this.a;
                String strB = xs7.B();
                if (strB.equals(context.getPackageName())) {
                    str = "tracer";
                } else {
                    str = "tracer-" + Uri.encode(strB.replace(':', '-'));
                }
                File fileN = ng5.N(new File(context.getCacheDir(), str), "tags");
                int iT = hr1.t(i2);
                if (iT == 0) {
                    int iT2 = hr1.t(i);
                    if (iT2 != 1) {
                        if (iT2 != 2) {
                            throw new AssertionError("Unreachable code");
                        }
                        if (fileN.exists()) {
                            try {
                                h2g.h(fileN);
                            } catch (IOException unused) {
                                fileN.toString();
                            }
                        }
                    } else if (fileN.exists()) {
                        try {
                            listL = ng5.L(fileN);
                        } catch (IOException unused2) {
                            fileN.toString();
                        }
                        this.d = listL;
                    } else {
                        listL = hw4.a;
                        this.d = listL;
                    }
                } else {
                    if (iT != 1) {
                        throw new AssertionError("Unreachable code");
                    }
                    if (t9e.$EnumSwitchMapping$0[hr1.t(i)] != 2) {
                        throw new AssertionError("Unreachable code");
                    }
                    if (fileN.exists()) {
                        try {
                            h2g.h(fileN);
                        } catch (IOException unused3) {
                            fileN.toString();
                        }
                    }
                    this.d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
