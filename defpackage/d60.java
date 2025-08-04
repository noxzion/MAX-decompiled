package defpackage;

import android.content.Context;
import androidx.camera.video.internal.audio.AudioSourceAccessException;
import androidx.camera.video.internal.audio.AudioStream$AudioStreamException;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;

/* loaded from: classes.dex */
public final class d60 {
    public final ryc a;
    public final ls0 d;
    public final hgd e;
    public final long f;
    public boolean i;
    public Executor j;
    public f2b k;
    public tx4 l;
    public mn m;
    public c60 n;
    public boolean o;
    public long p;
    public boolean q;
    public boolean r;
    public byte[] s;
    public double t;
    public final int v;
    public final AtomicReference b = new AtomicReference(null);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public int g = 1;
    public gs0 h = gs0.b;
    public long u = 0;

    public d60(m80 m80Var, ryc rycVar, Context context) throws AudioSourceAccessException {
        ryc rycVar2 = new ryc(rycVar);
        this.a = rycVar2;
        this.f = TimeUnit.MILLISECONDS.toNanos(CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS);
        try {
            ls0 ls0Var = new ls0(new g60(m80Var, context), m80Var);
            this.d = ls0Var;
            ls0Var.a(new nfc(4, this), rycVar2);
            this.e = new hgd(m80Var);
            this.v = m80Var.d;
        } catch (AudioStream$AudioStreamException | IllegalArgumentException e) {
            throw new AudioSourceAccessException("Unable to create AudioStream", e);
        }
    }

    public final void a() {
        Executor executor = this.j;
        f2b f2bVar = this.k;
        if (executor == null || f2bVar == null) {
            return;
        }
        boolean z = this.r || this.o || this.q;
        if (Objects.equals(this.b.getAndSet(Boolean.valueOf(z)), Boolean.valueOf(z))) {
            return;
        }
        executor.execute(new t50(f2bVar, z, 2));
    }

    public final void b(tx4 tx4Var) {
        tx4 tx4Var2 = this.l;
        gs0 gs0Var = null;
        if (tx4Var2 != null) {
            c60 c60Var = this.n;
            Objects.requireNonNull(c60Var);
            tx4Var2.r(c60Var);
            this.l = null;
            this.n = null;
            this.m = null;
            this.h = gs0.b;
            d();
        }
        if (tx4Var != null) {
            this.l = tx4Var;
            this.n = new c60(this, tx4Var);
            this.m = new mn(this, 3, tx4Var);
            try {
                ch7 ch7VarM = tx4Var.m();
                if (((vn1) ch7VarM).b.isDone()) {
                    gs0Var = (gs0) ((vn1) ch7VarM).b.get();
                }
            } catch (InterruptedException | ExecutionException unused) {
            }
            if (gs0Var != null) {
                this.h = gs0Var;
                d();
            }
            this.l.g(this.a, this.n);
        }
    }

    public final void c() {
        tx4 tx4Var = this.l;
        Objects.requireNonNull(tx4Var);
        vn1 vn1VarF = hwf.f(new qx4(tx4Var, 1));
        mn mnVar = this.m;
        Objects.requireNonNull(mnVar);
        ct0.a(vn1VarF, mnVar, this.a);
    }

    public final void d() {
        int i = this.g;
        ls0 ls0Var = this.d;
        if (i != 2) {
            if (this.i) {
                this.i = false;
                ls0Var.stop();
                return;
            }
            return;
        }
        boolean z = this.h == gs0.a;
        boolean z2 = !z;
        Executor executor = this.j;
        f2b f2bVar = this.k;
        if (executor != null && f2bVar != null && this.c.getAndSet(z2) != z2) {
            executor.execute(new b(f2bVar, z2));
        }
        if (!z) {
            if (this.i) {
                this.i = false;
                ls0Var.stop();
                return;
            }
            return;
        }
        if (this.i) {
            return;
        }
        try {
            ls0Var.start();
            this.o = false;
        } catch (AudioStream$AudioStreamException unused) {
            this.o = true;
            this.e.start();
            this.p = System.nanoTime();
            a();
        }
        this.i = true;
        c();
    }
}
