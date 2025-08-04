package defpackage;

import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class g12 extends qg0 {
    public int[] i;
    public int[] j;

    @Override // defpackage.i50
    public final void b(ByteBuffer byteBuffer) {
        int[] iArr = this.j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferJ = j(((iLimit - iPosition) / this.b.d) * this.c.d);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                byteBufferJ.putShort(byteBuffer.getShort((i * 2) + iPosition));
            }
            iPosition += this.b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferJ.flip();
    }

    @Override // defpackage.qg0
    public final g50 f(g50 g50Var) throws AudioProcessor$UnhandledAudioFormatException {
        int[] iArr = this.i;
        if (iArr == null) {
            return g50.e;
        }
        if (g50Var.c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(g50Var);
        }
        int length = iArr.length;
        int i = g50Var.b;
        boolean z = i != length;
        int i2 = 0;
        while (i2 < iArr.length) {
            int i3 = iArr[i2];
            if (i3 >= i) {
                throw new AudioProcessor$UnhandledAudioFormatException(g50Var);
            }
            z |= i3 != i2;
            i2++;
        }
        return z ? new g50(g50Var.a, iArr.length, 2) : g50.e;
    }

    @Override // defpackage.qg0
    public final void g() {
        this.j = this.i;
    }

    @Override // defpackage.qg0
    public final void i() {
        this.j = null;
        this.i = null;
    }
}
