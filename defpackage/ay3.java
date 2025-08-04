package defpackage;

import java.io.Closeable;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class ay3 implements Closeable {
    public Provider X;
    public Provider Y;
    public Provider Z;
    public Provider a;
    public ea6 b;
    public Provider c;
    public jj7 o;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((xic) ((a15) this.Y.get())).close();
    }
}
