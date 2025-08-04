package defpackage;

import android.os.SharedMemory;
import android.system.ErrnoException;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class is implements hl8, Closeable {
    public SharedMemory a;
    public ByteBuffer b;
    public final long c;

    public is(int i) throws ErrnoException {
        ez3.j(Boolean.valueOf(i > 0));
        try {
            SharedMemory sharedMemoryCreate = SharedMemory.create("AshmemMemoryChunk", i);
            this.a = sharedMemoryCreate;
            this.b = sharedMemoryCreate.mapReadWrite();
            this.c = System.identityHashCode(this);
        } catch (ErrnoException e) {
            throw new RuntimeException("Fail to create AshmemMemory", e);
        }
    }

    @Override // defpackage.hl8
    public final synchronized int S(int i, int i2, int i3, byte[] bArr) {
        int iB;
        bArr.getClass();
        this.b.getClass();
        iB = udd.b(i, i3, getSize());
        udd.j(i, bArr.length, i2, iB, getSize());
        this.b.position(i);
        this.b.get(bArr, i2, iB);
        return iB;
    }

    @Override // defpackage.hl8
    public final synchronized int U(int i, int i2, int i3, byte[] bArr) {
        int iB;
        bArr.getClass();
        this.b.getClass();
        iB = udd.b(i, i3, getSize());
        udd.j(i, bArr.length, i2, iB, getSize());
        this.b.position(i);
        this.b.put(bArr, i2, iB);
        return iB;
    }

    public final void a(hl8 hl8Var, int i) {
        if (!(hl8Var instanceof is)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        ez3.o(!isClosed());
        is isVar = (is) hl8Var;
        ez3.o(!isVar.isClosed());
        this.b.getClass();
        isVar.b.getClass();
        udd.j(0, isVar.getSize(), 0, i, getSize());
        this.b.position(0);
        isVar.b.position(0);
        byte[] bArr = new byte[i];
        this.b.get(bArr, 0, i);
        isVar.b.put(bArr, 0, i);
    }

    @Override // defpackage.hl8, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (!isClosed()) {
                SharedMemory sharedMemory = this.a;
                if (sharedMemory != null) {
                    sharedMemory.close();
                }
                ByteBuffer byteBuffer = this.b;
                if (byteBuffer != null) {
                    SharedMemory.unmap(byteBuffer);
                }
                this.b = null;
                this.a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.hl8
    public final long e0() {
        throw new UnsupportedOperationException("Cannot get the pointer of an  AshmemMemoryChunk");
    }

    @Override // defpackage.hl8
    public final int getSize() {
        this.a.getClass();
        return this.a.getSize();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x000e  */
    @Override // defpackage.hl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean isClosed() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.nio.ByteBuffer r0 = r1.b     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            android.os.SharedMemory r0 = r1.a     // Catch: java.lang.Throwable -> Lc
            if (r0 != 0) goto La
            goto Le
        La:
            r0 = 0
            goto Lf
        Lc:
            r0 = move-exception
            goto L11
        Le:
            r0 = 1
        Lf:
            monitor-exit(r1)
            return r0
        L11:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is.isClosed():boolean");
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
        ez3.j(Boolean.valueOf(i < getSize()));
        this.b.getClass();
        return this.b.get(i);
    }

    @Override // defpackage.hl8
    public final ByteBuffer r() {
        return this.b;
    }
}
