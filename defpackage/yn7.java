package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes2.dex */
public final class yn7 {
    public final Context a;
    public final Object b;
    public volatile int c;
    public lr d;
    public int e;
    public File f;
    public int g;
    public final ConcurrentLinkedQueue h;
    public final long i;

    public yn7(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.a = applicationContext;
        this.b = new Object();
        this.c = 1;
        this.e = 1;
        this.h = new ConcurrentLinkedQueue();
        this.i = System.currentTimeMillis();
    }

    public final void a(int i) {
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
                File fileN = ng5.N(new File(context.getCacheDir(), strB.equals(context.getPackageName()) ? "tracer" : "tracer-" + Uri.encode(strB.replace(':', '-'))), "logs");
                File fileN2 = ng5.N(fileN, "a.log");
                File fileN3 = ng5.N(fileN, "b.log");
                File fileN4 = ng5.N(fileN, "stash-a.log");
                File fileN5 = ng5.N(fileN, "stash-b.log");
                int iT = hr1.t(i2);
                if (iT == 0) {
                    int iT2 = hr1.t(i);
                    if (iT2 == 1) {
                        dr9.a(fileN4, fileN5);
                        wia[] wiaVarArr = {new wia(fileN2, fileN4), new wia(fileN3, fileN5)};
                        for (int i3 = 0; i3 < 2; i3++) {
                            wia wiaVar = wiaVarArr[i3];
                            File file = (File) wiaVar.a;
                            File file2 = (File) wiaVar.b;
                            if (file.exists()) {
                                try {
                                    file.renameTo(file2);
                                } catch (IOException unused) {
                                    file.toString();
                                    Objects.toString(file2);
                                }
                            }
                        }
                    } else if (iT2 == 2) {
                        this.d = dr9.c(fileN2, fileN3);
                        dr9.a(fileN2, fileN3);
                    } else {
                        if (iT2 != 3) {
                            throw new AssertionError("Unreachable code");
                        }
                        dr9.a(fileN4, fileN5);
                        dr9.a(fileN2, fileN3);
                    }
                } else if (iT == 1) {
                    int iT3 = hr1.t(i);
                    if (iT3 == 2) {
                        this.d = dr9.c(fileN4, fileN5);
                        dr9.a(fileN4, fileN5);
                    } else {
                        if (iT3 != 3) {
                            throw new AssertionError("Unreachable code");
                        }
                        dr9.a(fileN4, fileN5);
                    }
                } else {
                    if (iT != 2) {
                        throw new AssertionError("Unreachable code");
                    }
                    if (xn7.$EnumSwitchMapping$1[hr1.t(i)] != 3) {
                        throw new AssertionError("Unreachable code");
                    }
                    this.d = null;
                }
                this.c = i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
