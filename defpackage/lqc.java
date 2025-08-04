package defpackage;

import android.content.Context;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public abstract class lqc extends f3 implements f03 {
    public final hcd h;
    public volatile xw2 i;
    public cg4 j;
    public Locale k;

    public lqc(Context context, we5 we5Var) {
        super(context, "user.prefs", we5Var);
        this.h = icd.a(1, 0, 1);
    }

    public final void A(Long l) {
        k("user.Id", l);
        this.h.g(l);
    }

    @Override // defpackage.f3
    public synchronized void b() {
        super.b();
        this.i = null;
        this.h.g(Long.valueOf(s()));
    }

    public final long m() {
        return e("server.timeDelta", 0L) + System.currentTimeMillis();
    }

    public final synchronized long n() {
        try {
            if (this.i == null) {
                this.i = new xw2(new kqc(this, 1), new sic(2, this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.i.b + ((AtomicInteger) r0.c).getAndIncrement();
    }

    public final long o() {
        return e("user.chatsLastSync", 0L);
    }

    public final String p() {
        return this.g.getString("user.deviceAvatarPath", null);
    }

    public final String q() {
        return f("user.lang", "ru");
    }

    public final long r() {
        return this.g.getLong("user.stickersLastSync", 0L);
    }

    public final long s() {
        return e("user.Id", -1L);
    }

    public final n73 t() {
        return new n73(2, new w48(new ck5(this.h, new zm5(new kqc(this, 0), null))));
    }

    public final Locale u() {
        if (this.k == null) {
            this.k = new Locale(q());
        }
        return this.k;
    }

    public final void v(long j) {
        if (j > o()) {
            udd.p(this.e, "setChatsLastSync %d", Long.valueOf(j));
            k("user.chatsLastSync", Long.valueOf(j));
        }
    }

    public final void w(boolean z) {
        i("app.forceConnection", z);
    }

    public final void x(long j) {
        k("app.last.login.time", Long.valueOf(j));
    }

    public final void y(long j) {
        k("app.reset.at.time", Long.valueOf(j));
    }

    public final void z(long j) {
        k("server.timeDelta", Long.valueOf(j));
    }
}
