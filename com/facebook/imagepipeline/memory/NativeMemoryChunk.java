package com.facebook.imagepipeline.memory;

import defpackage.ez3;
import defpackage.hl8;
import defpackage.kjd;
import defpackage.lj4;
import defpackage.udd;
import java.io.Closeable;
import java.nio.ByteBuffer;

@lj4
/* loaded from: classes.dex */
public class NativeMemoryChunk implements hl8, Closeable {
    public final long a;
    public final int b;
    public boolean c;

    static {
        kjd.D("imagepipeline");
    }

    public NativeMemoryChunk(int i) {
        ez3.j(Boolean.valueOf(i > 0));
        this.b = i;
        this.a = nativeAllocate(i);
        this.c = false;
    }

    @lj4
    private static native long nativeAllocate(int i);

    @lj4
    private static native void nativeCopyFromByteArray(long j, byte[] bArr, int i, int i2);

    @lj4
    private static native void nativeCopyToByteArray(long j, byte[] bArr, int i, int i2);

    @lj4
    private static native void nativeFree(long j);

    @lj4
    private static native void nativeMemcpy(long j, long j2, int i);

    @lj4
    private static native byte nativeReadByte(long j);

    @Override // defpackage.hl8
    public final synchronized int S(int i, int i2, int i3, byte[] bArr) {
        int iB;
        bArr.getClass();
        ez3.o(!isClosed());
        iB = udd.b(i, i3, this.b);
        udd.j(i, bArr.length, i2, iB, this.b);
        nativeCopyToByteArray(this.a + i, bArr, i2, iB);
        return iB;
    }

    @Override // defpackage.hl8
    public final synchronized int U(int i, int i2, int i3, byte[] bArr) {
        int iB;
        bArr.getClass();
        ez3.o(!isClosed());
        iB = udd.b(i, i3, this.b);
        udd.j(i, bArr.length, i2, iB, this.b);
        nativeCopyFromByteArray(this.a + i, bArr, i2, iB);
        return iB;
    }

    public final void a(hl8 hl8Var, int i) {
        if (!(hl8Var instanceof NativeMemoryChunk)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        ez3.o(!isClosed());
        NativeMemoryChunk nativeMemoryChunk = (NativeMemoryChunk) hl8Var;
        ez3.o(!nativeMemoryChunk.isClosed());
        udd.j(0, nativeMemoryChunk.b, 0, i, this.b);
        long j = 0;
        nativeMemcpy(nativeMemoryChunk.a + j, this.a + j, i);
    }

    @Override // defpackage.hl8, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (!this.c) {
            this.c = true;
            nativeFree(this.a);
        }
    }

    @Override // defpackage.hl8
    public final long e0() {
        return this.a;
    }

    public final void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        Integer.toHexString(System.identityHashCode(this));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // defpackage.hl8
    public final int getSize() {
        return this.b;
    }

    @Override // defpackage.hl8
    public final synchronized boolean isClosed() {
        return this.c;
    }

    @Override // defpackage.hl8
    public final long m() {
        return this.a;
    }

    @Override // defpackage.hl8
    public final void n(hl8 hl8Var, int i) {
        hl8Var.getClass();
        if (hl8Var.m() == this.a) {
            Integer.toHexString(System.identityHashCode(this));
            Integer.toHexString(System.identityHashCode(hl8Var));
            Long.toHexString(this.a);
            ez3.j(Boolean.FALSE);
        }
        if (hl8Var.m() < this.a) {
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
        return nativeReadByte(this.a + i);
    }

    @Override // defpackage.hl8
    public final ByteBuffer r() {
        return null;
    }

    public NativeMemoryChunk() {
        this.b = 0;
        this.a = 0L;
        this.c = true;
    }
}
