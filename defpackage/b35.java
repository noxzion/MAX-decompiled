package defpackage;

import android.media.MediaCodec;
import androidx.media3.transformer.ExportException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class b35 extends c35 {
    public final k13 T0;
    public boolean U0;

    public b35(jg8 jg8Var, xw2 xw2Var, zs zsVar) {
        super(1, xw2Var, zsVar);
        this.T0 = jg8Var;
    }

    @Override // defpackage.c35
    public final boolean G() throws ExportException {
        n24 n24VarD = this.I0.d();
        if (n24VarD == null) {
            return false;
        }
        if (!this.U0) {
            if (this.J0.d()) {
                ByteBuffer byteBuffer = n24VarD.X;
                byteBuffer.getClass();
                byteBuffer.limit(0);
                n24VarD.a(4);
                this.K0 = this.I0.f();
                return false;
            }
            ByteBuffer byteBufferC = this.J0.c();
            if (byteBufferC == null) {
                return false;
            }
            n24VarD.x(byteBufferC.limit());
            n24VarD.X.put(byteBufferC).flip();
            w54 w54Var = this.J0;
            MediaCodec.BufferInfo bufferInfo = w54Var.f(false) ? w54Var.a : null;
            bufferInfo.getClass();
            n24VarD.Z = bufferInfo.presentationTimeUs;
            n24VarD.b = bufferInfo.flags;
            this.J0.i();
            this.U0 = true;
        }
        if (!this.I0.f()) {
            return false;
        }
        this.U0 = false;
        return true;
    }

    @Override // defpackage.c35
    public final void H(xu5 xu5Var) {
        this.J0 = this.T0.d(xu5Var);
    }

    @Override // defpackage.c35
    public final boolean P(n24 n24Var) {
        if (n24Var.f(4)) {
            return false;
        }
        long j = n24Var.Z - this.G0;
        n24Var.Z = j;
        if (this.J0 == null || j >= 0) {
            return false;
        }
        n24Var.v();
        return true;
    }

    @Override // defpackage.qi0
    public final String l() {
        return "ExoAssetLoaderAudioRenderer";
    }
}
