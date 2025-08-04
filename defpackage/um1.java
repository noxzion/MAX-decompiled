package defpackage;

import android.opengl.EGL14;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.webrtc.RendererCommon;
import org.webrtc.VideoFrame;
import ru.ok.android.externcalls.sdk.ui.internal.VoipVideoRenderer;

/* loaded from: classes2.dex */
public final class um1 extends sc1 {
    public static final AtomicInteger m = new AtomicInteger(0);
    public final String b;
    public final CopyOnWriteArrayList c;
    public final AtomicReference d;
    public final p7 e;
    public final b2b f;
    public tc1 g;
    public final Object h;
    public Surface i;
    public final String j;
    public RendererCommon.GlDrawer k;
    public final vm1 l;

    public um1(String str) {
        this.a = EGL14.EGL_NO_SURFACE;
        this.b = str;
        this.c = new CopyOnWriteArrayList();
        this.d = new AtomicReference(null);
        this.e = new p7(2, false);
        this.f = new b2b(7);
        this.h = new Object();
        this.j = "CallOpenGL_drawer_".concat(str);
        this.l = new vm1(str, new ke(15, this));
    }

    @Override // defpackage.sc1
    public final void a() {
        xwb xwbVar;
        synchronized (this.h) {
            this.i = null;
            tc1 tc1Var = this.g;
            if (tc1Var != null && (xwbVar = tc1Var.a) != null) {
                this.g = null;
                VideoFrame videoFrame = (VideoFrame) this.d.getAndSet(null);
                if (videoFrame != null) {
                    videoFrame.release();
                }
                RendererCommon.GlDrawer glDrawer = this.k;
                if (glDrawer != null) {
                    glDrawer.release();
                }
                this.k = null;
                int iDecrementAndGet = m.decrementAndGet();
                xwbVar.log(this.j, "Instance " + this.b + " released. Remaining count is " + iDecrementAndGet);
            }
        }
    }

    @Override // defpackage.sc1
    public final void b(tc1 tc1Var, rc1 rc1Var) {
        boolean z;
        boolean z2;
        float fFloatValue;
        VideoFrame videoFrame = (VideoFrame) this.d.getAndSet(null);
        if (videoFrame == null) {
            return;
        }
        p7 p7Var = this.e;
        synchronized (p7Var) {
            long j = p7Var.c;
            z = false;
            if (j > 0) {
                if (j != Long.MAX_VALUE) {
                    long jNanoTime = System.nanoTime();
                    long j2 = p7Var.b;
                    if (jNanoTime >= j2) {
                        long j3 = j2 + p7Var.c;
                        p7Var.b = j3;
                        p7Var.b = Math.max(j3, jNanoTime);
                        z2 = true;
                    }
                }
                z2 = false;
            } else {
                z2 = true;
            }
        }
        if (z2) {
            try {
                int rotatedWidth = videoFrame.getRotatedWidth();
                int rotatedHeight = videoFrame.getRotatedHeight();
                float f = rotatedWidth / rotatedHeight;
                b2b b2bVar = this.f;
                Float fValueOf = (Float) ((AtomicReference) b2bVar.b).get();
                if (fValueOf != null && fValueOf.floatValue() == 0.0f) {
                    z = true;
                }
                if (z) {
                    fValueOf = Float.valueOf(f);
                }
                float f2 = 1.0f;
                if (f > fValueOf.floatValue()) {
                    float fFloatValue2 = fValueOf.floatValue() / f;
                    fFloatValue = 1.0f;
                    f2 = fFloatValue2;
                } else {
                    fFloatValue = f / fValueOf.floatValue();
                }
                tc1Var.b(rc1Var, this, videoFrame, new xf1(f2, fFloatValue, ((AtomicBoolean) b2bVar.c).get()));
                this.l.f++;
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    VoipVideoRenderer.drawerListener$lambda$1(((pdf) ((tm1) it.next())).a, rotatedWidth, rotatedHeight);
                }
            } finally {
                videoFrame.release();
            }
        }
    }
}
