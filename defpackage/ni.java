package defpackage;

import android.graphics.Color;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ni implements nhc {
    public final bd4 a;
    public final h2d b;
    public az3 c;

    public ni(bd4 bd4Var, h2d h2dVar) {
        this.a = bd4Var;
        this.b = h2dVar;
    }

    @Override // defpackage.nhc
    public final void a(az3 az3Var, byte[] bArr, int i) {
        SystemClock.elapsedRealtime();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byte b = byteBufferWrap.get();
        byteBufferWrap.getShort();
        byteBufferWrap.getInt();
        if (b == 1) {
            byteBufferWrap.getShort();
        } else {
            byteBufferWrap.getInt();
        }
        byte b2 = byteBufferWrap.get();
        ByteBuffer byteBufferSlice = byteBufferWrap.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        int i2 = 0;
        if (b == 1) {
            int iRemaining = byteBufferSlice.remaining() / 4;
            float[] fArr = new float[iRemaining];
            while (i2 < iRemaining) {
                fArr[i2] = byteBufferSlice.getFloat();
                i2++;
            }
        } else if (b2 == 0) {
            int iRemaining2 = byteBufferSlice.remaining();
            float[] fArr2 = new float[iRemaining2];
            while (i2 < iRemaining2) {
                fArr2[i2] = (byteBufferSlice.get() & 255) * 0.003921569f;
                i2++;
            }
        } else if (b2 != 1 && b2 == 2) {
            Color.rgb(byteBufferSlice.get() & 255, byteBufferSlice.get() & 255, byteBufferSlice.get() & 255);
        }
        h2d h2dVar = this.b;
        ((AtomicInteger) h2dVar.Y).incrementAndGet();
        ((AtomicInteger) h2dVar.X).addAndGet(bArr.length);
        this.a.getClass();
    }
}
