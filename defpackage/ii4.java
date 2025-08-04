package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.Surface;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil$GlException;
import com.google.android.exoplayer2.ExoPlaybackException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.EglRenderer;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.feedback.internal.listeners.FeedbackListenerManagerImpl;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class ii4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ii4(tg5 tg5Var, Exception exc, long j) {
        this.a = 26;
        this.c = tg5Var;
        this.b = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ix4 ix4Var;
        Executor executor;
        boolean z;
        long j;
        long j2;
        boolean z2;
        long j3;
        switch (this.a) {
            case 0:
                ji4 ji4Var = (ji4) this.c;
                ji4Var.g--;
                SparseIntArray sparseIntArray = ji4Var.b;
                gi4 gi4Var = (gi4) this.b;
                int i = sparseIntArray.get(gi4Var.o) - 1;
                int i2 = gi4Var.o;
                if (i != 0) {
                    sparseIntArray.put(i2, i);
                    return;
                }
                sparseIntArray.delete(i2);
                ji4Var.c.remove(gi4Var);
                ji4Var.a.add(gi4Var);
                return;
            case 1:
                ki4 ki4Var = (ki4) this.c;
                ki4Var.g--;
                SparseIntArray sparseIntArray2 = ki4Var.b;
                gi4 gi4Var2 = (gi4) this.b;
                int i3 = sparseIntArray2.get(gi4Var2.o) - 1;
                int i4 = gi4Var2.o;
                if (i3 != 0) {
                    sparseIntArray2.put(i4, i3);
                    return;
                }
                sparseIntArray2.delete(i4);
                ki4Var.c.remove(gi4Var2);
                ki4Var.a.add(gi4Var2);
                return;
            case 2:
                rl4.a((rl4) this.b, ((ql4) this.c).b.l);
                return;
            case 3:
                final pp4 pp4Var = (pp4) this.c;
                pp4Var.X++;
                y4e y4eVar = (y4e) this.b;
                boolean z3 = y4eVar.f;
                np4 np4Var = pp4Var.a;
                w36.d((AtomicBoolean) np4Var.c, true);
                w36.c((Thread) np4Var.e);
                final SurfaceTexture surfaceTexture = new SurfaceTexture(z3 ? np4Var.o : np4Var.p);
                Size size = y4eVar.b;
                surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                final Surface surface = new Surface(surfaceTexture);
                y4eVar.b(surface, pp4Var.c, new rf3() { // from class: op4
                    @Override // defpackage.rf3
                    public final void accept(Object obj) {
                        pp4 pp4Var2 = pp4Var;
                        pp4Var2.getClass();
                        SurfaceTexture surfaceTexture2 = surfaceTexture;
                        surfaceTexture2.setOnFrameAvailableListener(null);
                        surfaceTexture2.release();
                        surface.release();
                        pp4Var2.X--;
                        pp4Var2.d();
                    }
                });
                if (y4eVar.f) {
                    pp4Var.x0 = surfaceTexture;
                    return;
                } else {
                    pp4Var.y0 = surfaceTexture;
                    surfaceTexture.setOnFrameAvailableListener(pp4Var, pp4Var.o);
                    return;
                }
            case 4:
                pp4 pp4Var2 = (pp4) this.c;
                vd6 vd6Var = pp4Var2.c;
                q4e q4eVar = (q4e) this.b;
                Surface surfaceD = q4eVar.d(vd6Var, new cv1(pp4Var2, 2, q4eVar));
                pp4Var2.a.p(surfaceD);
                pp4Var2.w0.put(q4eVar, surfaceD);
                return;
            case 5:
                ((EglRenderer) this.c).lambda$releaseEglSurface$3((Runnable) this.b);
                return;
            case 6:
                ((EglRenderer) this.c).lambda$release$0((CountDownLatch) this.b);
                return;
            case 7:
                ((xx4) this.c).m.remove((bx6) this.b);
                return;
            case 8:
                vx4 vx4Var = (vx4) this.b;
                Objects.requireNonNull(vx4Var);
                ((Executor) this.c).execute(new oc4(12, vx4Var));
                return;
            case 9:
                ((xx4) this.c).l.remove((sn1) this.b);
                return;
            case 10:
                ((ls9) ((Map.Entry) this.c).getKey()).a((gs0) this.b);
                return;
            case 11:
                ((ls9) this.c).a((gs0) this.b);
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                LinkedHashMap linkedHashMap = ((tx4) this.c).a;
                ls9 ls9Var = (ls9) this.b;
                ls9Var.getClass();
                linkedHashMap.remove(ls9Var);
                return;
            case 13:
                xx4 xx4Var = ((vx4) this.c).k;
                switch (hr1.t(xx4Var.D)) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        MediaCodec.CodecException codecException = (MediaCodec.CodecException) this.b;
                        xx4Var.b(1, codecException.getMessage(), codecException);
                        return;
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(me4.r(xx4Var.D)));
                }
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                vx4 vx4Var2 = (vx4) this.c;
                MediaFormat mediaFormat = (MediaFormat) this.b;
                if (vx4Var2.j) {
                    String str = vx4Var2.k.a;
                    return;
                }
                switch (hr1.t(vx4Var2.k.D)) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        synchronized (vx4Var2.k.b) {
                            xx4 xx4Var2 = vx4Var2.k;
                            ix4Var = xx4Var2.r;
                            executor = xx4Var2.s;
                        }
                        try {
                            executor.execute(new ii4(ix4Var, 15, mediaFormat));
                            return;
                        } catch (RejectedExecutionException unused) {
                            String str2 = vx4Var2.k.a;
                            return;
                        }
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(me4.r(vx4Var2.k.D)));
                }
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ((ix4) this.c).p(new r34(11, (MediaFormat) this.b));
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((ix4) this.c).m((yw4) this.b);
                return;
            case LangUtils.HASH_SEED /* 17 */:
                ((fx4) this.c).a((Surface) this.b);
                return;
            case 18:
                n45 n45Var = (n45) this.c;
                u45 u45Var = (u45) this.b;
                int i5 = n45Var.X0 - u45Var.b;
                n45Var.X0 = i5;
                boolean z4 = true;
                if (u45Var.e) {
                    n45Var.Y0 = u45Var.c;
                    n45Var.Z0 = true;
                }
                if (i5 == 0) {
                    vje vjeVar = ((uxa) u45Var.f).a;
                    if (!n45Var.v1.a.q() && vjeVar.q()) {
                        n45Var.w1 = -1;
                        n45Var.x1 = 0L;
                    }
                    if (!vjeVar.q()) {
                        List listAsList = Arrays.asList(((uza) vjeVar).k);
                        oyb.k(listAsList.size() == n45Var.E0.size());
                        for (int i6 = 0; i6 < listAsList.size(); i6++) {
                            ((l45) n45Var.E0.get(i6)).c = (vje) listAsList.get(i6);
                        }
                    }
                    if (n45Var.Z0) {
                        if (((uxa) u45Var.f).b.equals(n45Var.v1.b) && ((uxa) u45Var.f).d == n45Var.v1.s) {
                            z4 = false;
                        }
                        if (z4) {
                            if (vjeVar.q() || ((uxa) u45Var.f).b.b()) {
                                j = ((uxa) u45Var.f).d;
                            } else {
                                uxa uxaVar = (uxa) u45Var.f;
                                se8 se8Var = uxaVar.b;
                                long j4 = uxaVar.d;
                                Object obj = se8Var.a;
                                qje qjeVar = n45Var.D0;
                                vjeVar.h(obj, qjeVar);
                                j = j4 + qjeVar.e;
                            }
                            z = z4;
                            n45Var.Z0 = false;
                            n45Var.t2((uxa) u45Var.f, 1, z, n45Var.Y0, j, -1, false);
                            return;
                        }
                        z = z4;
                    } else {
                        z = false;
                    }
                    j = -9223372036854775807L;
                    n45Var.Z0 = false;
                    n45Var.t2((uxa) u45Var.f, 1, z, n45Var.Y0, j, -1, false);
                    return;
                }
                return;
            case 19:
                m45 m45Var = (m45) this.c;
                t45 t45Var = (t45) this.b;
                int i7 = m45Var.S0 - t45Var.c;
                m45Var.S0 = i7;
                boolean z5 = true;
                if (t45Var.d) {
                    m45Var.T0 = t45Var.e;
                    m45Var.U0 = true;
                }
                if (t45Var.f) {
                    m45Var.V0 = t45Var.g;
                }
                if (i7 == 0) {
                    uje ujeVar = t45Var.b.a;
                    if (!m45Var.o1.a.q() && ujeVar.q()) {
                        m45Var.p1 = -1;
                        m45Var.q1 = 0L;
                    }
                    if (!ujeVar.q()) {
                        List listAsList2 = Arrays.asList(((tza) ujeVar).w0);
                        swb.h(listAsList2.size() == m45Var.E0.size());
                        for (int i8 = 0; i8 < listAsList2.size(); i8++) {
                            ((k45) m45Var.E0.get(i8)).b = (uje) listAsList2.get(i8);
                        }
                    }
                    if (m45Var.U0) {
                        if (t45Var.b.b.equals(m45Var.o1.b) && t45Var.b.d == m45Var.o1.s) {
                            z5 = false;
                        }
                        if (z5) {
                            if (ujeVar.q() || t45Var.b.b.a()) {
                                j3 = t45Var.b.d;
                            } else {
                                txa txaVar = t45Var.b;
                                re8 re8Var = txaVar.b;
                                long j5 = txaVar.d;
                                Object obj2 = re8Var.a;
                                pje pjeVar = m45Var.D0;
                                ujeVar.h(obj2, pjeVar);
                                j3 = j5 + pjeVar.X;
                            }
                            j2 = j3;
                        } else {
                            j2 = -9223372036854775807L;
                        }
                        z2 = z5;
                    } else {
                        j2 = -9223372036854775807L;
                        z2 = false;
                    }
                    m45Var.U0 = false;
                    m45Var.q2(t45Var.b, 1, m45Var.V0, false, z2, m45Var.T0, j2, -1);
                    return;
                }
                return;
            case 20:
                kza kzaVar = (kza) this.b;
                ((y45) this.c).getClass();
                try {
                    synchronized (kzaVar) {
                    }
                    try {
                        kzaVar.a.a(kzaVar.d, kzaVar.e);
                        return;
                    } finally {
                        kzaVar.b(true);
                    }
                } catch (ExoPlaybackException e) {
                    oyb.b("Unexpected error delivering message on external thread.", e);
                    throw new RuntimeException(e);
                }
            case 21:
                lza lzaVar = (lza) this.b;
                ((z45) this.c).getClass();
                try {
                    synchronized (lzaVar) {
                    }
                    try {
                        lzaVar.a.a(lzaVar.d, lzaVar.e);
                        return;
                    } finally {
                        lzaVar.b(true);
                    }
                } catch (androidx.media3.exoplayer.ExoPlaybackException e2) {
                    ez3.B("Unexpected error delivering message on external thread.", e2);
                    throw new RuntimeException(e2);
                }
            case 22:
                y65 y65Var = (y65) this.c;
                y65Var.getClass();
                ((ew0) y65Var.a).v(new x65(y65Var, (CountDownLatch) this.b, 1));
                return;
            case 23:
                s39 s39Var = (s39) this.c;
                s39Var.getClass();
                ((qh7) s39Var.b).f(-1, new r34(s39Var, (iqe) this.b));
                return;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                ((FeedbackListenerManagerImpl) this.c).notifyResolvedFeedbackItems((ArrayList) ((List) this.b));
                return;
            case 25:
                tg5 tg5Var = (tg5) this.c;
                tg5Var.getClass();
                tg5Var.k.c(VideoFrameProcessingException.a((InterruptedException) this.b));
                return;
            case 26:
                ((tg5) this.c).k.c(VideoFrameProcessingException.a((Exception) this.b));
                return;
            case 27:
                tg5 tg5Var2 = (tg5) this.c;
                tg5Var2.getClass();
                tg5Var2.k.c(VideoFrameProcessingException.a((GlUtil$GlException) this.b));
                return;
            case 28:
                tg5 tg5Var3 = (tg5) this.c;
                tg5Var3.getClass();
                gjd gjdVar = (gjd) this.b;
                tg5Var3.k.o(gjdVar.a, gjdVar.b);
                return;
            default:
                z3d.L(((ij5) this.c).x0, ((hj5) this.b).a);
                return;
        }
    }

    public /* synthetic */ ii4(Object obj, int i, Object obj2) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }
}
