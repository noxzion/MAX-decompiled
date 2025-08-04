package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public final class e84 implements dj7 {
    public final /* synthetic */ f84 A0;
    public long X;
    public long Y;
    public long Z;
    public final Uri a;
    public final ul7 b = new ul7("DefaultHlsPlaylistTracker:MediaPlaylist", 1);
    public final qz3 c;
    public ni6 o;
    public long w0;
    public boolean x0;
    public IOException y0;
    public boolean z0;

    public e84(f84 f84Var, Uri uri) {
        this.A0 = f84Var;
        this.a = uri;
        this.c = ((nz3) ((x3a) f84Var.w0).b).a();
    }

    public static boolean a(e84 e84Var, long j) {
        e84Var.w0 = SystemClock.elapsedRealtime() + j;
        f84 f84Var = e84Var.A0;
        if (!e84Var.a.equals(f84Var.X)) {
            return false;
        }
        List list = ((vi6) f84Var.C0).e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            e84 e84Var2 = (e84) f84Var.b.get(((ti6) list.get(i)).a);
            e84Var2.getClass();
            if (jElapsedRealtime > e84Var2.w0) {
                Uri uri = e84Var2.a;
                f84Var.X = uri;
                e84Var2.e(f84Var.c(uri));
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.dj7
    public final void E(gj7 gj7Var, long j, long j2) {
        nja njaVar = (nja) gj7Var;
        xi6 xi6Var = (xi6) njaVar.Y;
        Uri uri = njaVar.o.c;
        yi7 yi7Var = new yi7(j2);
        if (xi6Var instanceof ni6) {
            f((ni6) xi6Var, yi7Var);
            ((jn) this.A0.z0).z(yi7Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        } else {
            ParserException parserExceptionB = ParserException.b(null, "Loaded playlist has unexpected type.");
            this.y0 = parserExceptionB;
            ((jn) this.A0.z0).C(yi7Var, 4, parserExceptionB, true);
        }
        ((mk9) this.A0.y0).getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    @Override // defpackage.dj7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.sz0 U(defpackage.gj7 r8, long r9, long r11, java.io.IOException r13, int r14) {
        /*
            r7 = this;
            nja r8 = (defpackage.nja) r8
            yi7 r9 = new yi7
            long r0 = r8.a
            fsd r10 = r8.o
            android.net.Uri r10 = r10.c
            r9.<init>(r11)
            java.lang.String r11 = "_HLS_msn"
            java.lang.String r10 = r10.getQueryParameter(r11)
            r3 = 0
            r11 = 1
            if (r10 == 0) goto L19
            r10 = r11
            goto L1a
        L19:
            r10 = r3
        L1a:
            boolean r12 = r13 instanceof androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser$DeltaUpdateException
            sz0 r0 = defpackage.ul7.X
            f84 r6 = r7.A0
            int r8 = r8.c
            if (r10 != 0) goto L26
            if (r12 == 0) goto L3e
        L26:
            boolean r10 = r13 instanceof androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException
            if (r10 == 0) goto L30
            r10 = r13
            androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException r10 = (androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException) r10
            int r10 = r10.o
            goto L33
        L30:
            r10 = 2147483647(0x7fffffff, float:NaN)
        L33:
            if (r12 != 0) goto L94
            r12 = 400(0x190, float:5.6E-43)
            if (r10 == r12) goto L94
            r12 = 503(0x1f7, float:7.05E-43)
            if (r10 != r12) goto L3e
            goto L94
        L3e:
            wi7 r10 = new wi7
            r10.<init>(r14, r13)
            java.util.concurrent.CopyOnWriteArrayList r12 = r6.c
            java.util.Iterator r12 = r12.iterator()
            r14 = r3
        L4a:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L5f
            java.lang.Object r1 = r12.next()
            dj6 r1 = (defpackage.dj6) r1
            android.net.Uri r2 = r7.a
            boolean r1 = r1.c(r2, r10, r3)
            r1 = r1 ^ r11
            r14 = r14 | r1
            goto L4a
        L5f:
            java.lang.Object r7 = r6.y0
            mk9 r7 = (defpackage.mk9) r7
            if (r14 == 0) goto L82
            r7.getClass()
            long r1 = defpackage.mk9.m(r10)
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r10 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r10 == 0) goto L7f
            sz0 r10 = new sz0
            r4 = 5
            r5 = 0
            r0 = r10
            r0.<init>(r1, r3, r4, r5)
        L7d:
            r0 = r10
            goto L82
        L7f:
            sz0 r10 = defpackage.ul7.Y
            goto L7d
        L82:
            boolean r10 = r0.a()
            r10 = r10 ^ r11
            java.lang.Object r11 = r6.z0
            jn r11 = (defpackage.jn) r11
            r11.C(r9, r8, r13, r10)
            if (r10 == 0) goto La6
            r7.getClass()
            goto La6
        L94:
            long r1 = android.os.SystemClock.elapsedRealtime()
            r7.Z = r1
            r7.c(r3)
            java.lang.Object r7 = r6.z0
            jn r7 = (defpackage.jn) r7
            int r10 = defpackage.oze.a
            r7.C(r9, r8, r13, r11)
        La6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e84.U(gj7, long, long, java.io.IOException, int):sz0");
    }

    public final Uri b() {
        ni6 ni6Var = this.o;
        Uri uri = this.a;
        if (ni6Var != null) {
            li6 li6Var = ni6Var.v;
            if (li6Var.a != -9223372036854775807L || li6Var.e) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                ni6 ni6Var2 = this.o;
                if (ni6Var2.v.e) {
                    builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ni6Var2.k + ni6Var2.r.size()));
                    ni6 ni6Var3 = this.o;
                    if (ni6Var3.n != -9223372036854775807L) {
                        ws6 ws6Var = ni6Var3.s;
                        int size = ws6Var.size();
                        if (!ws6Var.isEmpty() && ((ei6) gwf.t(ws6Var)).B0) {
                            size--;
                        }
                        builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                li6 li6Var2 = this.o.v;
                if (li6Var2.a != -9223372036854775807L) {
                    builderBuildUpon.appendQueryParameter("_HLS_skip", li6Var2.b ? "v2" : "YES");
                }
                return builderBuildUpon.build();
            }
        }
        return uri;
    }

    public final void c(boolean z) {
        e(z ? b() : this.a);
    }

    public final void d(Uri uri) {
        f84 f84Var = this.A0;
        nja njaVar = new nja(this.c, uri, 4, ((bj6) f84Var.x0).i((vi6) f84Var.C0, this.o));
        mk9 mk9Var = (mk9) f84Var.y0;
        int i = njaVar.c;
        ((jn) f84Var.z0).F(new yi7(njaVar.a, njaVar.b, this.b.F(njaVar, this, mk9Var.k(i))), i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void e(Uri uri) {
        this.w0 = 0L;
        if (this.x0) {
            return;
        }
        ul7 ul7Var = this.b;
        if (ul7Var.A() || ul7Var.w()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.Z;
        if (jElapsedRealtime >= j) {
            d(uri);
        } else {
            this.x0 = true;
            this.A0.o.postDelayed(new dr1(this, 22, uri), j - jElapsedRealtime);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(defpackage.ni6 r65, defpackage.yi7 r66) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e84.f(ni6, yi7):void");
    }

    @Override // defpackage.dj7
    public final void x(gj7 gj7Var, long j, long j2, boolean z) {
        nja njaVar = (nja) gj7Var;
        long j3 = njaVar.a;
        Uri uri = njaVar.o.c;
        yi7 yi7Var = new yi7(j2);
        f84 f84Var = this.A0;
        ((mk9) f84Var.y0).getClass();
        ((jn) f84Var.z0).x(yi7Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
