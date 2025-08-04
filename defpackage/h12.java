package defpackage;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class h12 extends rg0 {
    public int[] i;
    public int[] j;

    @Override // defpackage.k50
    public final void b(ByteBuffer byteBuffer) {
        int[] iArr = this.j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferK = k(((iLimit - iPosition) / this.b.d) * this.c.d);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                byteBufferK.putShort(byteBuffer.getShort((i * 2) + iPosition));
            }
            iPosition += this.b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferK.flip();
    }

    @Override // defpackage.rg0
    public final h50 g(h50 h50Var) throws AudioProcessor$UnhandledAudioFormatException {
        int[] iArr = this.i;
        if (iArr == null) {
            return h50.e;
        }
        if (h50Var.c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(h50Var);
        }
        int length = iArr.length;
        int i = h50Var.b;
        boolean z = i != length;
        int i2 = 0;
        while (i2 < iArr.length) {
            int i3 = iArr[i2];
            if (i3 >= i) {
                throw new AudioProcessor$UnhandledAudioFormatException(h50Var);
            }
            z |= i3 != i2;
            i2++;
        }
        return z ? new h50(h50Var.a, iArr.length, 2) : h50.e;
    }

    @Override // defpackage.rg0
    public final void h() {
        this.j = this.i;
    }

    @Override // defpackage.rg0
    public final void j() {
        this.j = null;
        this.i = null;
    }
}
