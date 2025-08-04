package defpackage;

import android.util.SparseArray;
import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class i12 extends rg0 {
    public final SparseArray i = new SparseArray();

    @Override // defpackage.k50
    public final void b(ByteBuffer byteBuffer) {
        j12 j12Var = (j12) this.i.get(this.b.b);
        oyb.l(j12Var);
        int iRemaining = byteBuffer.remaining() / this.b.d;
        ByteBuffer byteBufferK = k(this.c.d * iRemaining);
        n1g.E(byteBuffer, this.b, byteBufferK, this.c, j12Var, iRemaining, false, true);
        byteBufferK.flip();
    }

    @Override // defpackage.rg0
    public final h50 g(h50 h50Var) throws AudioProcessor$UnhandledAudioFormatException {
        if (h50Var.c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(h50Var);
        }
        j12 j12Var = (j12) this.i.get(h50Var.b);
        if (j12Var != null) {
            return j12Var.e ? h50.e : new h50(h50Var.a, j12Var.b, 2);
        }
        throw new AudioProcessor$UnhandledAudioFormatException("No mixing matrix for input channel count", h50Var);
    }
}
