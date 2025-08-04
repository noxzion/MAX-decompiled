package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;

/* loaded from: classes.dex */
public final class eyc implements ojc {
    public final ojc a;
    public final int b;
    public long c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ fyc f;

    public eyc(fyc fycVar, ojc ojcVar, int i) {
        this.f = fycVar;
        this.a = ojcVar;
        this.b = i;
    }

    @Override // defpackage.ojc
    public final Surface a() {
        return this.a.a();
    }

    @Override // defpackage.ojc
    public final int c() {
        return this.a.c();
    }

    @Override // defpackage.ojc
    public final n24 d() {
        return this.a.d();
    }

    @Override // defpackage.ojc
    public final void e() {
        fyc fycVar = this.f;
        fycVar.l.decrementAndGet();
        if (fycVar.b ? this.e : fycVar.n == fycVar.a.size() - 1) {
            this.a.e();
        } else if (fycVar.l.get() == 0) {
            fycVar.g.d(new pzb(10, this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    @Override // defpackage.ojc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f() {
        /*
            r7 = this;
            ojc r0 = r7.a
            n24 r0 = r0.d()
            defpackage.oyb.l(r0)
            long r1 = r7.c
            long r3 = r0.Z
            long r1 = r1 + r3
            fyc r3 = r7.f
            boolean r4 = r3.b
            r5 = 4
            r6 = 1
            if (r4 == 0) goto L48
            long r3 = r3.x
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L20
            boolean r1 = r7.d
            if (r1 == 0) goto L48
        L20:
            fyc r1 = r7.f
            boolean r1 = r1.y
            r2 = 0
            if (r1 == 0) goto L47
            boolean r1 = r7.d
            if (r1 != 0) goto L47
            java.nio.ByteBuffer r1 = r0.X
            r1.getClass()
            r1.limit(r2)
            r0.b = r5
            ojc r0 = r7.a
            boolean r0 = r0.f()
            defpackage.oyb.k(r0)
            r7.d = r6
            fyc r7 = r7.f
            java.util.concurrent.atomic.AtomicInteger r7 = r7.l
            r7.decrementAndGet()
        L47:
            return r2
        L48:
            boolean r1 = r0.f(r5)
            if (r1 == 0) goto La0
            fyc r1 = r7.f
            java.util.concurrent.atomic.AtomicInteger r1 = r1.l
            r1.decrementAndGet()
            fyc r1 = r7.f
            int r2 = r1.n
            ws6 r1 = r1.a
            int r1 = r1.size()
            int r1 = r1 - r6
            if (r2 < r1) goto L68
            fyc r1 = r7.f
            boolean r1 = r1.b
            if (r1 == 0) goto La0
        L68:
            int r1 = r7.b
            if (r1 != r6) goto L80
            fyc r1 = r7.f
            boolean r2 = r1.b
            if (r2 != 0) goto L80
            boolean r1 = r1.q
            if (r1 == 0) goto L80
            ojc r0 = r7.a
            boolean r0 = r0.f()
            defpackage.oyb.k(r0)
            goto L87
        L80:
            r0.v()
            r1 = 0
            r0.Z = r1
        L87:
            fyc r0 = r7.f
            java.util.concurrent.atomic.AtomicInteger r0 = r0.l
            int r0 = r0.get()
            if (r0 != 0) goto L9f
            fyc r0 = r7.f
            h8e r0 = r0.g
            pzb r1 = new pzb
            r2 = 10
            r1.<init>(r2, r7)
            r0.d(r1)
        L9f:
            return r6
        La0:
            ojc r7 = r7.a
            boolean r7 = r7.f()
            defpackage.oyb.k(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eyc.f():boolean");
    }

    @Override // defpackage.ojc
    public final int g(Bitmap bitmap, dke dkeVar) {
        if (this.f.b) {
            long j = -9223372036854775807L;
            while (true) {
                if (!dkeVar.hasNext()) {
                    break;
                }
                long next = dkeVar.next();
                if (this.c + next <= this.f.x) {
                    j = next;
                } else {
                    if (!this.f.y) {
                        return 2;
                    }
                    if (j == -9223372036854775807L) {
                        if (this.e) {
                            return 2;
                        }
                        this.e = true;
                        e();
                        return 3;
                    }
                    n14 n14Var = new n14(dkeVar.a(), j);
                    this.e = true;
                    dkeVar = n14Var;
                }
            }
        }
        return this.a.g(bitmap, dkeVar.a());
    }

    @Override // defpackage.ojc
    public final boolean h(long j) {
        long j2 = this.c + j;
        fyc fycVar = this.f;
        if (!fycVar.b || j2 < fycVar.x) {
            return this.a.h(j);
        }
        if (!this.f.y || this.e) {
            return false;
        }
        this.e = true;
        e();
        return false;
    }
}
