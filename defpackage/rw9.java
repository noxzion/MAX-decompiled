package defpackage;

import java.io.Closeable;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class rw9 implements Closeable {
    public static final Pattern b = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"", 2);
    public final xbc a;

    public rw9(xbc xbcVar) {
        this.a = xbcVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }
}
