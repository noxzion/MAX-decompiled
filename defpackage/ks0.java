package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class ks0 {
    public final int a;
    public final int b;
    public final ByteBuffer c;
    public long d;

    public ks0(ByteBuffer byteBuffer, p80 p80Var, int i, int i2) {
        byteBuffer.rewind();
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        if (iLimit != p80Var.a) {
            StringBuilder sbM = me4.m(iLimit, "Byte buffer size is not match with packet info: ", " != ");
            sbM.append(p80Var.a);
            throw new IllegalStateException(sbM.toString());
        }
        this.a = i;
        this.b = i2;
        this.c = byteBuffer;
        this.d = p80Var.b;
    }

    public final p80 a(ByteBuffer byteBuffer) {
        int iRemaining;
        long j = this.d;
        ByteBuffer byteBuffer2 = this.c;
        int iPosition = byteBuffer2.position();
        int iPosition2 = byteBuffer.position();
        if (byteBuffer2.remaining() > byteBuffer.remaining()) {
            iRemaining = byteBuffer.remaining();
            this.d += r1g.j(this.b, r1g.D(this.a, iRemaining));
            ByteBuffer byteBufferDuplicate = byteBuffer2.duplicate();
            byteBufferDuplicate.position(iPosition).limit(iPosition + iRemaining);
            byteBuffer.put(byteBufferDuplicate).limit(iPosition2 + iRemaining).position(iPosition2);
        } else {
            iRemaining = byteBuffer2.remaining();
            byteBuffer.put(byteBuffer2).limit(iPosition2 + iRemaining).position(iPosition2);
        }
        byteBuffer2.position(iPosition + iRemaining);
        return new p80(iRemaining, j);
    }
}
