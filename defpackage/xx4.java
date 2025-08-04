package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.LruCache;
import android.util.Range;
import android.view.Surface;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import androidx.camera.video.internal.compat.quirk.SignalEosOutputBufferNotComeQuirk;
import androidx.camera.video.internal.encoder.InvalidConfigException;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class xx4 implements hx4 {
    public static final Range E = Range.create(Long.MAX_VALUE, Long.MAX_VALUE);
    public Future C;
    public int D;
    public final String a;
    public final boolean c;
    public final MediaFormat d;
    public final MediaCodec e;
    public final ex4 f;
    public final u2 g;
    public final ryc h;
    public final ch7 i;
    public final sn1 j;
    public final kje p;
    public final Object b = new Object();
    public final ArrayDeque k = new ArrayDeque();
    public final ArrayDeque l = new ArrayDeque();
    public final HashSet m = new HashSet();
    public final HashSet n = new HashSet();
    public final ArrayDeque o = new ArrayDeque();
    public final xhd q = new xhd();
    public ix4 r = ix4.r;
    public Executor s = pa2.j();
    public Range t = E;
    public long u = 0;
    public boolean v = false;
    public Long w = null;
    public ScheduledFuture x = null;
    public vx4 y = null;
    public boolean z = false;
    public boolean A = false;
    public boolean B = false;

    public xx4(Executor executor, kx4 kx4Var) throws InvalidConfigException, IOException {
        executor.getClass();
        kx4Var.getClass();
        LruCache lruCache = m13.a;
        try {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(kx4Var.a());
            this.e = mediaCodecCreateEncoderByType;
            MediaCodecInfo codecInfo = mediaCodecCreateEncoderByType.getCodecInfo();
            this.h = new ryc(executor);
            MediaFormat mediaFormatB = kx4Var.b();
            this.d = mediaFormatB;
            kje kjeVarC = kx4Var.c();
            this.p = kjeVarC;
            if (kx4Var instanceof l80) {
                this.a = "AudioEncoder";
                this.c = false;
                this.f = new tx4(this);
                j30 j30Var = new j30(codecInfo, kx4Var.a());
                Objects.requireNonNull(((MediaCodecInfo.CodecCapabilities) j30Var.b).getAudioCapabilities());
                this.g = j30Var;
            } else {
                if (!(kx4Var instanceof ib0)) {
                    throw new InvalidConfigException("Unknown encoder config type");
                }
                this.a = "VideoEncoder";
                this.c = true;
                this.f = new wx4(this);
                r3f r3fVar = new r3f(codecInfo, kx4Var.a());
                if (mediaFormatB.containsKey("bitrate")) {
                    int integer = mediaFormatB.getInteger("bitrate");
                    int iIntValue = ((Integer) r3fVar.c.getBitrateRange().clamp(Integer.valueOf(integer))).intValue();
                    if (integer != iIntValue) {
                        mediaFormatB.setInteger("bitrate", iIntValue);
                    }
                }
                this.g = r3fVar;
            }
            Objects.toString(kjeVarC);
            Objects.toString(mediaFormatB);
            try {
                h();
                AtomicReference atomicReference = new AtomicReference();
                this.i = ct0.A(hwf.f(new yr0(atomicReference, 4)));
                sn1 sn1Var = (sn1) atomicReference.get();
                sn1Var.getClass();
                this.j = sn1Var;
                i(1);
            } catch (MediaCodec.CodecException e) {
                throw new InvalidConfigException(e);
            }
        } catch (IOException | IllegalArgumentException e2) {
            throw new InvalidConfigException(e2);
        }
    }

    public final ch7 a() {
        switch (hr1.t(this.D)) {
            case 0:
                return new as6(1, new IllegalStateException("Encoder is not started yet."));
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                AtomicReference atomicReference = new AtomicReference();
                vn1 vn1VarF = hwf.f(new yr0(atomicReference, 3));
                sn1 sn1Var = (sn1) atomicReference.get();
                sn1Var.getClass();
                this.l.offer(sn1Var);
                sn1Var.a(new ii4(this, 9, sn1Var), this.h);
                c();
                return vn1VarF;
            case 7:
                return new as6(1, new IllegalStateException("Encoder is in error state."));
            case 8:
                return new as6(1, new IllegalStateException("Encoder is released."));
            default:
                throw new IllegalStateException("Unknown state: ".concat(me4.r(this.D)));
        }
    }

    public final void b(int i, String str, Throwable th) {
        switch (hr1.t(this.D)) {
            case 0:
                d(i, str, th);
                h();
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                i(8);
                l(new nx4(this, i, str, th, 0));
                break;
        }
    }

    public final void c() {
        while (true) {
            ArrayDeque arrayDeque = this.l;
            if (arrayDeque.isEmpty()) {
                return;
            }
            ArrayDeque arrayDeque2 = this.k;
            if (arrayDeque2.isEmpty()) {
                return;
            }
            sn1 sn1Var = (sn1) arrayDeque.poll();
            Objects.requireNonNull(sn1Var);
            Integer num = (Integer) arrayDeque2.poll();
            Objects.requireNonNull(num);
            try {
                bx6 bx6Var = new bx6(this.e, num.intValue());
                if (sn1Var.b(bx6Var)) {
                    this.m.add(bx6Var);
                    ct0.A(bx6Var.d).c(new ii4(this, 7, bx6Var), this.h);
                } else {
                    bx6Var.a();
                }
            } catch (MediaCodec.CodecException e) {
                b(1, e.getMessage(), e);
                return;
            }
        }
    }

    public final void d(int i, String str, Throwable th) {
        ix4 ix4Var;
        Executor executor;
        synchronized (this.b) {
            ix4Var = this.r;
            executor = this.s;
        }
        try {
            executor.execute(new g5(ix4Var, i, str, th));
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void e() {
        this.q.getClass();
        this.h.execute(new mx4(this, xhd.m(), 0));
    }

    public final void f() {
        Surface surface;
        HashSet hashSet;
        if (this.z) {
            this.e.stop();
            this.z = false;
        }
        this.e.release();
        ex4 ex4Var = this.f;
        if (ex4Var instanceof wx4) {
            wx4 wx4Var = (wx4) ex4Var;
            synchronized (wx4Var.a) {
                surface = wx4Var.b;
                wx4Var.b = null;
                hashSet = new HashSet(wx4Var.c);
                wx4Var.c.clear();
            }
            if (surface != null) {
                surface.release();
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((Surface) it.next()).release();
            }
        }
        i(9);
        this.j.b(null);
    }

    public final void g() {
        this.e.setParameters(wn6.g(0, "request-sync"));
    }

    public final void h() {
        fx4 fx4Var;
        Executor executor;
        this.t = E;
        this.u = 0L;
        this.o.clear();
        this.k.clear();
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            ((sn1) it.next()).c();
        }
        this.l.clear();
        this.e.reset();
        this.z = false;
        this.A = false;
        this.B = false;
        this.v = false;
        ScheduledFuture scheduledFuture = this.x;
        Surface surfaceCreateInputSurface = null;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.x = null;
        }
        Future future = this.C;
        if (future != null) {
            future.cancel(false);
            this.C = null;
        }
        vx4 vx4Var = this.y;
        if (vx4Var != null) {
            vx4Var.j = true;
        }
        vx4 vx4Var2 = new vx4(this);
        this.y = vx4Var2;
        this.e.setCallback(vx4Var2);
        this.e.configure(this.d, (Surface) null, (MediaCrypto) null, 1);
        ex4 ex4Var = this.f;
        if (ex4Var instanceof wx4) {
            wx4 wx4Var = (wx4) ex4Var;
            wx4Var.getClass();
            EncoderNotUsePersistentInputSurfaceQuirk encoderNotUsePersistentInputSurfaceQuirk = (EncoderNotUsePersistentInputSurfaceQuirk) xf4.a.j(EncoderNotUsePersistentInputSurfaceQuirk.class);
            synchronized (wx4Var.a) {
                try {
                    if (encoderNotUsePersistentInputSurfaceQuirk == null) {
                        if (wx4Var.b == null) {
                            surfaceCreateInputSurface = MediaCodec.createPersistentInputSurface();
                            wx4Var.b = surfaceCreateInputSurface;
                        }
                        wx4Var.Y.e.setInputSurface(wx4Var.b);
                    } else {
                        Surface surface = wx4Var.b;
                        if (surface != null) {
                            wx4Var.c.add(surface);
                        }
                        surfaceCreateInputSurface = wx4Var.Y.e.createInputSurface();
                        wx4Var.b = surfaceCreateInputSurface;
                    }
                    fx4Var = wx4Var.o;
                    executor = wx4Var.X;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (surfaceCreateInputSurface == null || fx4Var == null || executor == null) {
                return;
            }
            try {
                ((ryc) executor).execute(new ii4((cwe) fx4Var, 17, surfaceCreateInputSurface));
            } catch (RejectedExecutionException unused) {
                String str = wx4Var.Y.a;
            }
        }
    }

    public final void i(int i) {
        if (this.D == i) {
            return;
        }
        this.D = i;
    }

    public final void j() {
        ex4 ex4Var = this.f;
        if (ex4Var instanceof tx4) {
            ((tx4) ex4Var).a(false);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                arrayList.add(ct0.A(((bx6) it.next()).d));
            }
            ct0.K(arrayList).c(new lx4(this, 0), this.h);
            return;
        }
        if (ex4Var instanceof wx4) {
            try {
                if (xf4.a.j(SignalEosOutputBufferNotComeQuirk.class) != null) {
                    vx4 vx4Var = this.y;
                    ryc rycVar = this.h;
                    Future future = this.C;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.C = pa2.A().schedule(new ii4(rycVar, 8, vx4Var), 1000L, TimeUnit.MILLISECONDS);
                }
                this.e.signalEndOfInputStream();
                this.B = true;
            } catch (MediaCodec.CodecException e) {
                b(1, e.getMessage(), e);
            }
        }
    }

    public final void k() {
        this.q.getClass();
        this.h.execute(new mx4(this, xhd.m(), 1));
    }

    public final void l(Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = this.n;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(ct0.A(((yw4) it.next()).X));
        }
        HashSet hashSet2 = this.m;
        Iterator it2 = hashSet2.iterator();
        while (it2.hasNext()) {
            arrayList.add(ct0.A(((bx6) it2.next()).d));
        }
        if (!arrayList.isEmpty()) {
            hashSet.size();
            hashSet2.size();
        }
        ct0.K(arrayList).c(new g5(this, arrayList, runnable, 29), this.h);
    }
}
