package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public final class d84 implements cj7 {
    public long X;
    public long Y;
    public long Z;
    public final Uri a;
    public final jj7 b = new jj7("DefaultHlsPlaylistTracker:MediaPlaylist");
    public final oz3 c;
    public mi6 o;
    public long w0;
    public boolean x0;
    public IOException y0;
    public final /* synthetic */ f84 z0;

    public d84(f84 f84Var, Uri uri) {
        this.z0 = f84Var;
        this.a = uri;
        this.c = ((mz3) ((e3) f84Var.w0).a).a();
    }

    public static boolean a(d84 d84Var, long j) {
        d84Var.w0 = SystemClock.elapsedRealtime() + j;
        f84 f84Var = d84Var.z0;
        if (!d84Var.a.equals(f84Var.X)) {
            return false;
        }
        List list = ((ui6) f84Var.C0).e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            d84 d84Var2 = (d84) f84Var.b.get(((si6) list.get(i)).a);
            d84Var2.getClass();
            if (jElapsedRealtime > d84Var2.w0) {
                Uri uri = d84Var2.a;
                f84Var.X = uri;
                d84Var2.c(f84Var.c(uri));
                return false;
            }
        }
        return true;
    }

    public final void b(Uri uri) {
        f84 f84Var = this.z0;
        mja mjaVar = new mja(this.c, uri, 4, ((aj6) f84Var.x0).m((ui6) f84Var.C0, this.o));
        lk9 lk9Var = (lk9) f84Var.y0;
        int i = mjaVar.c;
        ((af8) f84Var.z0).k(new xi7(mjaVar.a, mjaVar.b, this.b.G(mjaVar, this, lk9Var.h(i))), i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void c(Uri uri) {
        this.w0 = 0L;
        if (this.x0) {
            return;
        }
        jj7 jj7Var = this.b;
        if (jj7Var.C() || jj7Var.B()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.Z;
        if (jElapsedRealtime >= j) {
            b(uri);
        } else {
            this.x0 = true;
            this.z0.o.postDelayed(new dr1(this, 21, uri), j - jElapsedRealtime);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(defpackage.mi6 r65) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d84.d(mi6):void");
    }

    @Override // defpackage.cj7
    public final void g(fj7 fj7Var, long j, long j2, boolean z) {
        mja mjaVar = (mja) fj7Var;
        long j3 = mjaVar.a;
        esd esdVar = mjaVar.o;
        xi7 xi7Var = new xi7(j3, mjaVar.b, esdVar.c, esdVar.o, j, j2, esdVar.b);
        f84 f84Var = this.z0;
        ((lk9) f84Var.y0).getClass();
        ((af8) f84Var.z0).d(xi7Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // defpackage.cj7
    public final void q(fj7 fj7Var, long j, long j2) {
        mja mjaVar = (mja) fj7Var;
        wi6 wi6Var = (wi6) mjaVar.Y;
        long j3 = mjaVar.a;
        xz3 xz3Var = mjaVar.b;
        esd esdVar = mjaVar.o;
        xi7 xi7Var = new xi7(j3, xz3Var, esdVar.c, esdVar.o, j, j2, esdVar.b);
        if (wi6Var instanceof mi6) {
            d((mi6) wi6Var);
            ((af8) this.z0.z0).f(xi7Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        } else {
            ParserException parserExceptionB = ParserException.b(null, "Loaded playlist has unexpected type.");
            this.y0 = parserExceptionB;
            ((af8) this.z0.z0).i(xi7Var, 4, parserExceptionB, true);
        }
        ((lk9) this.z0.y0).getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    @Override // defpackage.cj7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.sz0 y(defpackage.fj7 r19, long r20, long r22, java.io.IOException r24, int r25) {
        /*
            r18 = this;
            r0 = r18
            r1 = r24
            r2 = r19
            mja r2 = (defpackage.mja) r2
            xi7 r15 = new xi7
            long r4 = r2.a
            esd r3 = r2.o
            android.net.Uri r13 = r3.c
            java.util.Map r8 = r3.o
            long r11 = r3.b
            xz3 r6 = r2.b
            r3 = r15
            r7 = r13
            r9 = r20
            r16 = r11
            r11 = r22
            r19 = r15
            r15 = r13
            r13 = r16
            r3.<init>(r4, r6, r7, r8, r9, r11, r13)
            java.lang.String r3 = "_HLS_msn"
            java.lang.String r3 = r15.getQueryParameter(r3)
            r4 = 1
            r8 = 0
            if (r3 == 0) goto L32
            r3 = r4
            goto L33
        L32:
            r3 = r8
        L33:
            boolean r5 = r1 instanceof com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser$DeltaUpdateException
            sz0 r6 = defpackage.jj7.X
            android.net.Uri r7 = r0.a
            f84 r11 = r0.z0
            int r2 = r2.c
            if (r3 != 0) goto L41
            if (r5 == 0) goto L5b
        L41:
            boolean r3 = r1 instanceof com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException
            if (r3 == 0) goto L4b
            r3 = r1
            com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException r3 = (com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException) r3
            int r3 = r3.c
            goto L4e
        L4b:
            r3 = 2147483647(0x7fffffff, float:NaN)
        L4e:
            if (r5 != 0) goto L58
            r5 = 400(0x190, float:5.6E-43)
            if (r3 == r5) goto L58
            r5 = 503(0x1f7, float:7.05E-43)
            if (r3 != r5) goto L5b
        L58:
            r5 = r19
            goto Lb3
        L5b:
            wi7 r0 = new wi7
            r3 = r25
            r0.<init>(r3, r1)
            java.util.concurrent.CopyOnWriteArrayList r3 = r11.c
            java.util.Iterator r3 = r3.iterator()
            r5 = r8
        L69:
            boolean r9 = r3.hasNext()
            if (r9 == 0) goto L7c
            java.lang.Object r9 = r3.next()
            cj6 r9 = (defpackage.cj6) r9
            boolean r9 = r9.e(r7, r0, r8)
            r9 = r9 ^ r4
            r5 = r5 | r9
            goto L69
        L7c:
            java.lang.Object r3 = r11.y0
            lk9 r3 = (defpackage.lk9) r3
            if (r5 == 0) goto L9f
            r3.getClass()
            long r6 = defpackage.lk9.j(r0)
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r0 == 0) goto L9c
            sz0 r0 = new sz0
            r9 = 4
            r10 = 0
            r5 = r0
            r5.<init>(r6, r8, r9, r10)
        L9a:
            r6 = r0
            goto L9f
        L9c:
            sz0 r0 = defpackage.jj7.Y
            goto L9a
        L9f:
            boolean r0 = r6.a()
            r0 = r0 ^ r4
            java.lang.Object r4 = r11.z0
            af8 r4 = (defpackage.af8) r4
            r5 = r19
            r4.i(r5, r2, r1, r0)
            if (r0 == 0) goto Lc5
            r3.getClass()
            goto Lc5
        Lb3:
            long r8 = android.os.SystemClock.elapsedRealtime()
            r0.Z = r8
            r0.c(r7)
            java.lang.Object r0 = r11.z0
            af8 r0 = (defpackage.af8) r0
            int r3 = defpackage.mze.a
            r0.i(r5, r2, r1, r4)
        Lc5:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d84.y(fj7, long, long, java.io.IOException, int):sz0");
    }
}
