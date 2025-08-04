package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class zr0 implements xw4 {
    public final ByteBuffer a;
    public final MediaCodec.BufferInfo b;
    public final sn1 c;

    public zr0(xw4 xw4Var) {
        MediaCodec.BufferInfo bufferInfoF = xw4Var.F();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        bufferInfo.set(0, bufferInfoF.size, bufferInfoF.presentationTimeUs, bufferInfoF.flags);
        this.b = bufferInfo;
        ByteBuffer byteBufferR = xw4Var.r();
        MediaCodec.BufferInfo bufferInfoF2 = xw4Var.F();
        byteBufferR.position(bufferInfoF2.offset);
        byteBufferR.limit(bufferInfoF2.offset + bufferInfoF2.size);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bufferInfoF2.size);
        byteBufferAllocate.order(byteBufferR.order());
        byteBufferAllocate.put(byteBufferR);
        byteBufferAllocate.flip();
        this.a = byteBufferAllocate;
        AtomicReference atomicReference = new AtomicReference();
        hwf.f(new yr0(atomicReference, 0));
        sn1 sn1Var = (sn1) atomicReference.get();
        sn1Var.getClass();
        this.c = sn1Var;
    }

    @Override // defpackage.xw4
    public final MediaCodec.BufferInfo F() {
        return this.b;
    }

    @Override // defpackage.xw4
    public final boolean I() {
        return (this.b.flags & 1) != 0;
    }

    @Override // defpackage.xw4
    public final long Y() {
        return this.b.presentationTimeUs;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.c.b(null);
    }

    @Override // defpackage.xw4
    public final ByteBuffer r() {
        return this.a;
    }

    @Override // defpackage.xw4
    public final long size() {
        return this.b.size;
    }
}
