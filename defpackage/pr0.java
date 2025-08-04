package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class pr0 extends InputStream {
    public final /* synthetic */ int a;
    public final /* synthetic */ at0 b;

    public /* synthetic */ pr0(at0 at0Var, int i) {
        this.a = i;
        this.b = at0Var;
    }

    private final void m() {
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        switch (this.a) {
            case 0:
                return (int) Math.min(((wr0) this.b).b, Integer.MAX_VALUE);
            default:
                v0c v0cVar = (v0c) this.b;
                if (v0cVar.b) {
                    throw new IOException("closed");
                }
                return (int) Math.min(v0cVar.a.b, Integer.MAX_VALUE);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.a) {
            case 0:
                break;
            default:
                ((v0c) this.b).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        switch (this.a) {
            case 0:
                wr0 wr0Var = (wr0) this.b;
                if (wr0Var.b > 0) {
                    return wr0Var.readByte() & 255;
                }
                return -1;
            default:
                v0c v0cVar = (v0c) this.b;
                if (v0cVar.b) {
                    throw new IOException("closed");
                }
                wr0 wr0Var2 = v0cVar.a;
                if (wr0Var2.b == 0) {
                    if (v0cVar.c.c(wr0Var2, 8192) == -1) {
                        return -1;
                    }
                }
                return wr0Var2.readByte() & 255;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return ((wr0) this.b) + ".inputStream()";
            default:
                return ((v0c) this.b) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        switch (this.a) {
            case 0:
                return ((wr0) this.b).e0(bArr, i, i2);
            default:
                v0c v0cVar = (v0c) this.b;
                if (!v0cVar.b) {
                    oyb.i(bArr.length, i, i2);
                    wr0 wr0Var = v0cVar.a;
                    if (wr0Var.b == 0) {
                        if (v0cVar.c.c(wr0Var, 8192) == -1) {
                            return -1;
                        }
                    }
                    return wr0Var.e0(bArr, i, i2);
                }
                throw new IOException("closed");
        }
    }
}
