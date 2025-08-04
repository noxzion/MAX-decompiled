package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class yw4 implements xw4 {
    public final vn1 X;
    public final sn1 Y;
    public final AtomicBoolean Z = new AtomicBoolean(false);
    public final MediaCodec a;
    public final MediaCodec.BufferInfo b;
    public final int c;
    public final ByteBuffer o;

    public yw4(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        mediaCodec.getClass();
        this.a = mediaCodec;
        this.c = i;
        this.o = mediaCodec.getOutputBuffer(i);
        this.b = bufferInfo;
        AtomicReference atomicReference = new AtomicReference();
        this.X = hwf.f(new yr0(atomicReference, 2));
        sn1 sn1Var = (sn1) atomicReference.get();
        sn1Var.getClass();
        this.Y = sn1Var;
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
        sn1 sn1Var = this.Y;
        if (this.Z.getAndSet(true)) {
            return;
        }
        try {
            this.a.releaseOutputBuffer(this.c, false);
            sn1Var.b(null);
        } catch (IllegalStateException e) {
            sn1Var.d(e);
        }
    }

    @Override // defpackage.xw4
    public final ByteBuffer r() {
        if (this.Z.get()) {
            throw new IllegalStateException("encoded data is closed.");
        }
        MediaCodec.BufferInfo bufferInfo = this.b;
        int i = bufferInfo.offset;
        ByteBuffer byteBuffer = this.o;
        byteBuffer.position(i);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        return byteBuffer;
    }

    @Override // defpackage.xw4
    public final long size() {
        return this.b.size;
    }
}
