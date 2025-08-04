package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.transformer.ExportException;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class n8f extends qjc {
    public final ydc e;
    public final m8f f;
    public final n24 g;
    public final long h;
    public volatile long i;
    public boolean j;

    public n8f(Context context, xu5 xu5Var, iqe iqeVar, lk9 lk9Var, List list, k4f k4fVar, l13 l13Var, ad9 ad9Var, xle xleVar, s39 s39Var, pv0 pv0Var, long j, boolean z) throws ExportException {
        super(xu5Var, ad9Var);
        this.h = j;
        this.i = -9223372036854775807L;
        z23 z23Var = xu5Var.A;
        z23Var.getClass();
        z23 z23Var2 = z23Var.c == 2 ? Objects.equals(xu5Var.n, "image/jpeg_r") ? new z23(6, 1, 7, -1, -1, null) : z23.h : z23Var;
        uu5 uu5VarA = xu5Var.a();
        uu5VarA.z = z23Var2;
        m8f m8fVar = new m8f(l13Var, new xu5(uu5VarA), ad9Var.b.b(2), iqeVar, s39Var);
        this.f = m8fVar;
        this.g = new n24(0);
        try {
            ydc ydcVar = new ydc(this, context, z ? new gk9(18) : new qqe(k4fVar), (m8fVar.g == 2 && z23.g(z23Var)) ? z23.h : z23Var2, xleVar, pv0Var, lk9Var, list);
            this.e = ydcVar;
            ydcVar.a();
        } catch (VideoFrameProcessingException e) {
            throw new ExportException("Video frame processing error", e, 5001);
        }
    }

    @Override // defpackage.qjc
    public final ob6 j(gs4 gs4Var, xu5 xu5Var, int i) throws ExportException {
        try {
            return ((tqe) this.e.b).h(i);
        } catch (VideoFrameProcessingException e) {
            throw new ExportException("Video frame processing error", e, 5001);
        }
    }

    @Override // defpackage.qjc
    public final n24 k() {
        n24 n24Var = this.g;
        m8f m8fVar = this.f;
        MediaCodec.BufferInfo bufferInfo = null;
        n24Var.X = m8fVar.i != null ? m8fVar.i.c() : null;
        if (this.g.X == null) {
            return null;
        }
        m8f m8fVar2 = this.f;
        if (m8fVar2.i != null) {
            w54 w54Var = m8fVar2.i;
            if (w54Var.f(false)) {
                bufferInfo = w54Var.a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0) {
            if (((tqe) this.e.b).k() != this.j || this.i == -9223372036854775807L || bufferInfo.size <= 0) {
                this.j = true;
            } else {
                bufferInfo.presentationTimeUs = this.i;
            }
        }
        n24 n24Var2 = this.g;
        n24Var2.Z = bufferInfo.presentationTimeUs;
        n24Var2.b = bufferInfo.flags;
        return n24Var2;
    }

    @Override // defpackage.qjc
    public final xu5 l() throws ExportException {
        m8f m8fVar = this.f;
        if (m8fVar.i == null) {
            return null;
        }
        w54 w54Var = m8fVar.i;
        w54Var.f(false);
        xu5 xu5Var = w54Var.j;
        if (xu5Var == null || m8fVar.j == 0) {
            return xu5Var;
        }
        uu5 uu5VarA = xu5Var.a();
        uu5VarA.v = m8fVar.j;
        return new xu5(uu5VarA);
    }

    @Override // defpackage.qjc
    public final boolean m() {
        m8f m8fVar = this.f;
        return m8fVar.i != null && m8fVar.i.d();
    }

    @Override // defpackage.qjc
    public final void o() {
        this.e.release();
        m8f m8fVar = this.f;
        if (m8fVar.i != null) {
            m8fVar.i.h();
        }
        m8fVar.k = true;
    }

    @Override // defpackage.qjc
    public final void p() throws ExportException {
        m8f m8fVar = this.f;
        if (m8fVar.i != null) {
            m8fVar.i.i();
        }
    }
}
