package defpackage;

import androidx.media3.decoder.DecoderInputBuffer$InsufficientCapacityException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class n24 extends rx {
    public ByteBuffer X;
    public boolean Y;
    public long Z;
    public xu5 c;
    public final nw3 o;
    public ByteBuffer w0;
    public final int x0;
    public final int y0;

    static {
        g78.a("media3.decoder");
    }

    public n24(int i) {
        super(3);
        this.o = new nw3(1);
        this.x0 = i;
        this.y0 = 0;
    }

    public void v() {
        this.b = 0;
        ByteBuffer byteBuffer = this.X;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.w0;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.Y = false;
    }

    public final ByteBuffer w(int i) {
        int i2 = this.x0;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.X;
        throw new DecoderInputBuffer$InsufficientCapacityException(rf0.g("Buffer too small (", byteBuffer == null ? 0 : byteBuffer.capacity(), " < ", i, ")"));
    }

    public final void x(int i) {
        int i2 = i + this.y0;
        ByteBuffer byteBuffer = this.X;
        if (byteBuffer == null) {
            this.X = w(i2);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (iCapacity >= i3) {
            this.X = byteBuffer;
            return;
        }
        ByteBuffer byteBufferW = w(i3);
        byteBufferW.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferW.put(byteBuffer);
        }
        this.X = byteBufferW;
    }

    public final void y() {
        ByteBuffer byteBuffer = this.X;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.w0;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
