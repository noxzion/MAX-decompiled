package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class h3 {
    public static final h3 c;
    public static final h3 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (n3.o) {
            d = null;
            c = null;
        } else {
            d = new h3(false, null);
            c = new h3(true, null);
        }
    }

    public h3(boolean z, CancellationException cancellationException) {
        this.a = z;
        this.b = cancellationException;
    }
}
