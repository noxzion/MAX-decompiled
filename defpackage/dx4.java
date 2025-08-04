package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class dx4 extends qjc implements ob6 {
    public static final ByteBuffer o = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    public final xu5 e;
    public final long f;
    public final AtomicLong g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentLinkedQueue i;
    public volatile boolean j;
    public long k;
    public boolean l;
    public long m;
    public n24 n;

    public dx4(xu5 xu5Var, iqe iqeVar, ad9 ad9Var, s39 s39Var, long j) {
        super(xu5Var, ad9Var);
        this.e = xu5Var;
        this.f = j;
        this.g = new AtomicLong();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        s39Var.h(iqeVar);
    }

    @Override // defpackage.mx9
    public final void b(gs4 gs4Var, long j, xu5 xu5Var, boolean z) {
        AtomicLong atomicLong = this.g;
        this.k = atomicLong.get();
        atomicLong.addAndGet(j);
    }

    @Override // defpackage.ojc
    public final n24 d() {
        if (this.n == null) {
            n24 n24Var = (n24) this.h.poll();
            this.n = n24Var;
            if (!this.l) {
                if (n24Var == null) {
                    n24 n24Var2 = new n24(2);
                    this.n = n24Var2;
                    n24Var2.X = o;
                } else {
                    long j = this.m;
                    n24Var.X.getClass();
                    this.m = j - r0.capacity();
                }
            }
        }
        return this.n;
    }

    @Override // defpackage.ojc
    public final boolean f() {
        n24 n24Var = this.n;
        n24Var.getClass();
        this.n = null;
        if (n24Var.f(4)) {
            this.j = true;
        } else {
            n24Var.Z = this.k + this.f + n24Var.Z;
            this.i.add(n24Var);
        }
        if (!this.l) {
            int size = this.i.size() + this.h.size();
            long j = this.m;
            n24Var.X.getClass();
            long jCapacity = j + r0.capacity();
            this.m = jCapacity;
            this.l = size >= 10 && (size >= 200 || jCapacity >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
        }
        return true;
    }

    @Override // defpackage.qjc
    public final ob6 j(gs4 gs4Var, xu5 xu5Var, int i) {
        return this;
    }

    @Override // defpackage.qjc
    public final n24 k() {
        return (n24) this.i.peek();
    }

    @Override // defpackage.qjc
    public final xu5 l() {
        return this.e;
    }

    @Override // defpackage.qjc
    public final boolean m() {
        return this.j && this.i.isEmpty();
    }

    @Override // defpackage.qjc
    public final void o() {
    }

    @Override // defpackage.qjc
    public final void p() {
        n24 n24Var = (n24) this.i.remove();
        n24Var.v();
        n24Var.Z = 0L;
        this.h.add(n24Var);
    }
}
