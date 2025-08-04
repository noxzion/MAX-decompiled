package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import androidx.camera.video.internal.compat.quirk.CodecStuckOnFlushQuirk;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class vx4 extends MediaCodec.Callback {
    public final kd8 a;
    public final boolean b;
    public boolean c = false;
    public boolean d = false;
    public boolean e = false;
    public long f = 0;
    public long g = 0;
    public boolean h = false;
    public boolean i = false;
    public boolean j = false;
    public final /* synthetic */ xx4 k;

    public vx4(xx4 xx4Var) {
        this.k = xx4Var;
        this.b = true;
        if (xx4Var.c) {
            xhd xhdVar = xx4Var.q;
            kje kjeVar = xx4Var.p;
            CameraUseInconsistentTimebaseQuirk cameraUseInconsistentTimebaseQuirk = (CameraUseInconsistentTimebaseQuirk) xf4.a.j(CameraUseInconsistentTimebaseQuirk.class);
            kd8 kd8Var = new kd8();
            kd8Var.o = -1L;
            kd8Var.a = xhdVar;
            kd8Var.b = kjeVar;
            kd8Var.c = cameraUseInconsistentTimebaseQuirk;
            this.a = kd8Var;
        } else {
            this.a = null;
        }
        if (((CodecStuckOnFlushQuirk) xf4.a.j(CodecStuckOnFlushQuirk.class)) == null || !"video/mp4v-es".equals(xx4Var.d.getString("mime"))) {
            return;
        }
        this.b = false;
    }

    public final void a() {
        xx4 xx4Var;
        ix4 ix4Var;
        Executor executor;
        if (this.e) {
            return;
        }
        this.e = true;
        Future future = this.k.C;
        if (future != null) {
            future.cancel(false);
            this.k.C = null;
        }
        synchronized (this.k.b) {
            xx4Var = this.k;
            ix4Var = xx4Var.r;
            executor = xx4Var.s;
        }
        xx4Var.l(new px4((Object) this, executor, (Object) ix4Var, 1));
    }

    public final void b(yw4 yw4Var, ix4 ix4Var, Executor executor) {
        xx4 xx4Var = this.k;
        xx4Var.n.add(yw4Var);
        ct0.a(ct0.A(yw4Var.X), new nu7((Object) this, (Object) yw4Var, false), xx4Var.h);
        try {
            executor.execute(new ii4(ix4Var, 16, yw4Var));
        } catch (RejectedExecutionException unused) {
            yw4Var.close();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        this.k.h.execute(new ii4(this, 13, codecException));
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        this.k.h.execute(new n30(i, 8, this));
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        this.k.h.execute(new nx4(this, bufferInfo, mediaCodec, i, 1));
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        this.k.h.execute(new ii4(this, 14, mediaFormat));
    }
}
