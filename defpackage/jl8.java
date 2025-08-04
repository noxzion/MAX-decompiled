package defpackage;

import java.io.Closeable;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class jl8 implements Closeable {
    public final int a;
    public e13 b;

    public jl8(int i, e13 e13Var) {
        e13Var.getClass();
        if (!(i >= 0 && i <= ((hl8) e13Var.e0()).getSize())) {
            throw new IllegalArgumentException();
        }
        this.b = e13Var.clone();
        this.a = i;
    }

    public final synchronized void S(int i, int i2, int i3, byte[] bArr) {
        m();
        if (!(i + i3 <= this.a)) {
            throw new IllegalArgumentException();
        }
        this.b.getClass();
        ((hl8) this.b.e0()).S(i, i2, i3, bArr);
    }

    public final synchronized int U() {
        m();
        return this.a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        e13.S(this.b);
        this.b = null;
    }

    public final synchronized void m() {
        synchronized (this) {
        }
        if (!e13.n0(this.b)) {
            throw new RuntimeException() { // from class: com.facebook.common.memory.PooledByteBuffer$ClosedException
            };
        }
    }

    public final synchronized long n() {
        m();
        this.b.getClass();
        return ((hl8) this.b.e0()).e0();
    }

    public final synchronized byte o(int i) {
        m();
        ez3.j(Boolean.valueOf(i >= 0));
        ez3.j(Boolean.valueOf(i < this.a));
        this.b.getClass();
        return ((hl8) this.b.e0()).o(i);
    }

    public final synchronized ByteBuffer r() {
        this.b.getClass();
        return ((hl8) this.b.e0()).r();
    }
}
