package defpackage;

import java.io.Closeable;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class xo8 implements Closeable {
    public final Closeable X;
    public final /* synthetic */ int a;
    public final wr0 b;
    public final boolean c;
    public final Object o;

    public xo8(boolean z, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.c = z;
                wr0 wr0Var = new wr0();
                this.b = wr0Var;
                Inflater inflater = new Inflater(true);
                this.o = inflater;
                this.X = new yv6(new v0c(wr0Var), inflater);
                break;
            default:
                this.c = z;
                wr0 wr0Var2 = new wr0();
                this.b = wr0Var2;
                Deflater deflater = new Deflater(-1, true);
                this.o = deflater;
                this.X = new gd4(wr0Var2, deflater);
                break;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        switch (this.a) {
            case 0:
                ((gd4) this.X).close();
                break;
            default:
                ((yv6) this.X).close();
                break;
        }
    }
}
