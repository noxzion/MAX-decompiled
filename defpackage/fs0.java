package defpackage;

import java.io.Closeable;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class fs0 implements hl8, Closeable {
    public ByteBuffer a;
    public final int b;
    public final long c = System.identityHashCode(this);

    public fs0(int i) {
        this.a = ByteBuffer.allocateDirect(i);
        this.b = i;
    }

    @Override // defpackage.hl8
    public final synchronized int S(int i, int i2, int i3, byte[] bArr) {
        int iB;
        bArr.getClass();
        ez3.o(!isClosed());
        this.a.getClass();
        iB = udd.b(i, i3, this.b);
        udd.j(i, bArr.length, i2, iB, this.b);
        this.a.position(i);
        this.a.get(bArr, i2, iB);
        return iB;
    }

    @Override // defpackage.hl8
    public final synchronized int U(int i, int i2, int i3, byte[] bArr) {
        int iB;
        bArr.getClass();
        ez3.o(!isClosed());
        this.a.getClass();
        iB = udd.b(i, i3, this.b);
        udd.j(i, bArr.length, i2, iB, this.b);
        this.a.position(i);
        this.a.put(bArr, i2, iB);
        return iB;
    }

    public final void a(hl8 hl8Var, int i) {
        if (!(hl8Var instanceof fs0)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        ez3.o(!isClosed());
        fs0 fs0Var = (fs0) hl8Var;
        ez3.o(!fs0Var.isClosed());
        this.a.getClass();
        udd.j(0, fs0Var.b, 0, i, this.b);
        this.a.position(0);
        ByteBuffer byteBufferR = fs0Var.r();
        byteBufferR.getClass();
        byteBufferR.position(0);
        byte[] bArr = new byte[i];
        this.a.get(bArr, 0, i);
        byteBufferR.put(bArr, 0, i);
    }

    @Override // defpackage.hl8, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.a = null;
    }

    @Override // defpackage.hl8
    public final long e0() {
        throw new UnsupportedOperationException("Cannot get the pointer of a BufferMemoryChunk");
    }

    @Override // defpackage.hl8
    public final int getSize() {
        return this.b;
    }

    @Override // defpackage.hl8
    public final synchronized boolean isClosed() {
        return this.a == null;
    }

    @Override // defpackage.hl8
    public final long m() {
        return this.c;
    }

    @Override // defpackage.hl8
    public final void n(hl8 hl8Var, int i) {
        hl8Var.getClass();
        long jM = hl8Var.m();
        long j = this.c;
        if (jM == j) {
            Long.toHexString(j);
            Long.toHexString(hl8Var.m());
            ez3.j(Boolean.FALSE);
        }
        if (hl8Var.m() < this.c) {
            synchronized (hl8Var) {
                synchronized (this) {
                    a(hl8Var, i);
                }
            }
        } else {
            synchronized (this) {
                synchronized (hl8Var) {
                    a(hl8Var, i);
                }
            }
        }
    }

    @Override // defpackage.hl8
    public final synchronized byte o(int i) {
        ez3.o(!isClosed());
        ez3.j(Boolean.valueOf(i >= 0));
        ez3.j(Boolean.valueOf(i < this.b));
        this.a.getClass();
        return this.a.get(i);
    }

    @Override // defpackage.hl8
    public final synchronized ByteBuffer r() {
        return this.a;
    }
}
