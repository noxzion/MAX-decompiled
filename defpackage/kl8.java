package defpackage;

import com.facebook.imagepipeline.memory.MemoryPooledByteBufferOutputStream$InvalidStreamException;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class kl8 extends OutputStream {
    public final il8 a;
    public t54 b;
    public int c;

    public kl8(il8 il8Var, int i) {
        if (i <= 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.a = il8Var;
        this.c = 0;
        this.b = e13.p0(il8Var.get(i), il8Var, e13.Y);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        e13.S(this.b);
        this.b = null;
        this.c = -1;
        m();
    }

    public final void m() throws IOException {
        try {
            super.close();
        } catch (IOException e) {
            bm3.z(e);
            throw null;
        }
    }

    public final jl8 n() {
        if (!e13.n0(this.b)) {
            throw new MemoryPooledByteBufferOutputStream$InvalidStreamException();
        }
        t54 t54Var = this.b;
        if (t54Var != null) {
            return new jl8(this.c, t54Var);
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            if (e13.n0(this.b)) {
                int i3 = this.c + i2;
                if (e13.n0(this.b)) {
                    t54 t54Var = this.b;
                    if (t54Var != null) {
                        if (i3 > ((hl8) t54Var.e0()).getSize()) {
                            il8 il8Var = this.a;
                            hl8 hl8Var = (hl8) il8Var.get(i3);
                            t54 t54Var2 = this.b;
                            if (t54Var2 != null) {
                                ((hl8) t54Var2.e0()).n(hl8Var, this.c);
                                this.b.close();
                                this.b = e13.p0(hl8Var, il8Var, e13.Y);
                            } else {
                                throw new IllegalStateException("Required value was null.".toString());
                            }
                        }
                        t54 t54Var3 = this.b;
                        if (t54Var3 != null) {
                            ((hl8) t54Var3.e0()).U(this.c, i, i2, bArr);
                            this.c += i2;
                            return;
                        }
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    throw new IllegalStateException("Required value was null.".toString());
                }
                throw new MemoryPooledByteBufferOutputStream$InvalidStreamException();
            }
            throw new MemoryPooledByteBufferOutputStream$InvalidStreamException();
        }
        StringBuilder sbI = rf0.i("length=", bArr.length, "; regionStart=", i, "; regionLength=");
        sbI.append(i2);
        throw new ArrayIndexOutOfBoundsException(sbI.toString());
    }

    public kl8(il8 il8Var) {
        this(il8Var, il8Var.z0[0]);
    }
}
