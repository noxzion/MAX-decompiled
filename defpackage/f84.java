package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import androidx.work.WorkRequest;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class f84 implements cj7, dj7 {
    public static final hs1 E0 = new hs1();
    public static final hs1 F0 = new hs1();
    public Object A0;
    public Object B0;
    public Object C0;
    public Object D0;
    public Uri X;
    public boolean Y;
    public Handler o;
    public final Object w0;
    public final Object x0;
    public final Object y0;
    public Object z0;
    public final /* synthetic */ int a = 0;
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public final HashMap b = new HashMap();
    public long Z = -9223372036854775807L;

    public f84(e3 e3Var, lk9 lk9Var, aj6 aj6Var) {
        this.w0 = e3Var;
        this.x0 = aj6Var;
        this.y0 = lk9Var;
    }

    @Override // defpackage.dj7
    public void E(gj7 gj7Var, long j, long j2) {
        vi6 vi6Var;
        nja njaVar = (nja) gj7Var;
        xi6 xi6Var = (xi6) njaVar.Y;
        boolean z = xi6Var instanceof ni6;
        if (z) {
            String str = xi6Var.a;
            vi6 vi6Var2 = vi6.l;
            Uri uri = Uri.parse(str);
            uu5 uu5Var = new uu5();
            uu5Var.a = "0";
            uu5Var.l = c49.l("application/x-mpegURL");
            vi6Var = new vi6("", Collections.emptyList(), Collections.singletonList(new ti6(uri, new xu5(uu5Var), null, null, null, null)), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
        } else {
            vi6Var = (vi6) xi6Var;
        }
        this.C0 = vi6Var;
        this.X = ((ti6) vi6Var.e.get(0)).a;
        this.c.add(new c84(this));
        List list = vi6Var.d;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Uri uri2 = (Uri) list.get(i);
            this.b.put(uri2, new e84(this, uri2));
        }
        Uri uri3 = njaVar.o.c;
        yi7 yi7Var = new yi7(j2);
        e84 e84Var = (e84) this.b.get(this.X);
        if (z) {
            e84Var.f((ni6) xi6Var, yi7Var);
        } else {
            e84Var.c(false);
        }
        ((mk9) this.y0).getClass();
        ((jn) this.z0).z(yi7Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // defpackage.dj7
    public sz0 U(gj7 gj7Var, long j, long j2, IOException iOException, int i) {
        long jMin;
        nja njaVar = (nja) gj7Var;
        long j3 = njaVar.a;
        Uri uri = njaVar.o.c;
        yi7 yi7Var = new yi7(j2);
        ((mk9) this.y0).getClass();
        if ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader$UnexpectedLoaderException)) {
            jMin = -9223372036854775807L;
            break;
        }
        int i2 = DataSourceException.b;
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).a == 2008) {
                jMin = -9223372036854775807L;
                break;
            }
        }
        jMin = Math.min((i - 1) * 1000, 5000);
        boolean z = jMin == -9223372036854775807L;
        ((jn) this.z0).C(yi7Var, njaVar.c, iOException, z);
        return z ? ul7.Y : new sz0(jMin, 0, 5, false);
    }

    public mi6 a(Uri uri, boolean z) {
        HashMap map = this.b;
        mi6 mi6Var = ((d84) map.get(uri)).o;
        if (mi6Var != null && z && !uri.equals(this.X)) {
            List list = ((ui6) this.C0).e;
            int i = 0;
            while (true) {
                if (i >= list.size()) {
                    break;
                }
                if (uri.equals(((si6) list.get(i)).a)) {
                    mi6 mi6Var2 = (mi6) this.D0;
                    if (mi6Var2 == null || !mi6Var2.o) {
                        this.X = uri;
                        d84 d84Var = (d84) map.get(uri);
                        mi6 mi6Var3 = d84Var.o;
                        if (mi6Var3 == null || !mi6Var3.o) {
                            d84Var.c(c(uri));
                        } else {
                            this.D0 = mi6Var3;
                            ((oi6) ((ej6) this.B0)).q(mi6Var3);
                        }
                    }
                } else {
                    i++;
                }
            }
        }
        return mi6Var;
    }

    public ni6 b(Uri uri, boolean z) {
        HashMap map = this.b;
        ni6 ni6Var = ((e84) map.get(uri)).o;
        if (ni6Var != null && z) {
            if (!uri.equals(this.X)) {
                List list = ((vi6) this.C0).e;
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        break;
                    }
                    if (uri.equals(((ti6) list.get(i)).a)) {
                        ni6 ni6Var2 = (ni6) this.D0;
                        if (ni6Var2 == null || !ni6Var2.o) {
                            this.X = uri;
                            e84 e84Var = (e84) map.get(uri);
                            ni6 ni6Var3 = e84Var.o;
                            if (ni6Var3 == null || !ni6Var3.o) {
                                e84Var.e(c(uri));
                            } else {
                                this.D0 = ni6Var3;
                                ((pi6) ((fj6) this.B0)).v(ni6Var3);
                            }
                        }
                    } else {
                        i++;
                    }
                }
            }
            e84 e84Var2 = (e84) map.get(uri);
            ni6 ni6Var4 = e84Var2.o;
            if (!e84Var2.z0) {
                e84Var2.z0 = true;
                if (ni6Var4 != null && !ni6Var4.o) {
                    e84Var2.c(true);
                }
            }
        }
        return ni6Var;
    }

    public final Uri c(Uri uri) {
        fi6 fi6Var;
        gi6 gi6Var;
        switch (this.a) {
            case 0:
                mi6 mi6Var = (mi6) this.D0;
                if (mi6Var == null || !mi6Var.v.e || (fi6Var = (fi6) mi6Var.t.get(uri)) == null) {
                    return uri;
                }
                Uri.Builder builderBuildUpon = uri.buildUpon();
                builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(fi6Var.b));
                int i = fi6Var.c;
                if (i != -1) {
                    builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
                }
                return builderBuildUpon.build();
            default:
                ni6 ni6Var = (ni6) this.D0;
                if (ni6Var == null || !ni6Var.v.e || (gi6Var = (gi6) ni6Var.t.get(uri)) == null) {
                    return uri;
                }
                Uri.Builder builderBuildUpon2 = uri.buildUpon();
                builderBuildUpon2.appendQueryParameter("_HLS_msn", String.valueOf(gi6Var.b));
                int i2 = gi6Var.c;
                if (i2 != -1) {
                    builderBuildUpon2.appendQueryParameter("_HLS_part", String.valueOf(i2));
                }
                return builderBuildUpon2.build();
        }
    }

    public final boolean d(Uri uri) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                d84 d84Var = (d84) this.b.get(uri);
                if (d84Var.o != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long jMax = Math.max(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, mze.M(d84Var.o.u));
                    mi6 mi6Var = d84Var.o;
                    if (mi6Var.o || (i = mi6Var.d) == 2 || i == 1 || d84Var.X + jMax > jElapsedRealtime) {
                        break;
                    }
                }
                break;
            default:
                e84 e84Var = (e84) this.b.get(uri);
                if (e84Var.o != null) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long jMax2 = Math.max(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, oze.h0(e84Var.o.u));
                    ni6 ni6Var = e84Var.o;
                    if (ni6Var.o || (i2 = ni6Var.d) == 2 || i2 == 1 || e84Var.X + jMax2 > jElapsedRealtime2) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // defpackage.cj7
    public void g(fj7 fj7Var, long j, long j2, boolean z) {
        mja mjaVar = (mja) fj7Var;
        long j3 = mjaVar.a;
        esd esdVar = mjaVar.o;
        xi7 xi7Var = new xi7(j3, mjaVar.b, esdVar.c, esdVar.o, j, j2, esdVar.b);
        ((lk9) this.y0).getClass();
        ((af8) this.z0).d(xi7Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // defpackage.cj7
    public void q(fj7 fj7Var, long j, long j2) {
        ui6 ui6Var;
        mja mjaVar = (mja) fj7Var;
        wi6 wi6Var = (wi6) mjaVar.Y;
        boolean z = wi6Var instanceof mi6;
        if (z) {
            String str = wi6Var.a;
            ui6 ui6Var2 = ui6.n;
            Uri uri = Uri.parse(str);
            tu5 tu5Var = new tu5();
            tu5Var.a = "0";
            tu5Var.j = "application/x-mpegURL";
            ui6Var = new ui6("", Collections.emptyList(), Collections.singletonList(new si6(uri, new vu5(tu5Var), null, null, null, null)), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
        } else {
            ui6Var = (ui6) wi6Var;
        }
        this.C0 = ui6Var;
        this.X = ((si6) ui6Var.e.get(0)).a;
        this.c.add(new b84(this));
        List list = ui6Var.d;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Uri uri2 = (Uri) list.get(i);
            this.b.put(uri2, new d84(this, uri2));
        }
        long j3 = mjaVar.a;
        xz3 xz3Var = mjaVar.b;
        esd esdVar = mjaVar.o;
        xi7 xi7Var = new xi7(j3, xz3Var, esdVar.c, esdVar.o, j, j2, esdVar.b);
        d84 d84Var = (d84) this.b.get(this.X);
        if (z) {
            d84Var.d((mi6) wi6Var);
        } else {
            d84Var.c(d84Var.a);
        }
        ((lk9) this.y0).getClass();
        ((af8) this.z0).f(xi7Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // defpackage.dj7
    public void x(gj7 gj7Var, long j, long j2, boolean z) {
        nja njaVar = (nja) gj7Var;
        long j3 = njaVar.a;
        Uri uri = njaVar.o.c;
        yi7 yi7Var = new yi7(j2);
        ((mk9) this.y0).getClass();
        ((jn) this.z0).x(yi7Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // defpackage.cj7
    public sz0 y(fj7 fj7Var, long j, long j2, IOException iOException, int i) {
        long jMin;
        mja mjaVar = (mja) fj7Var;
        long j3 = mjaVar.a;
        esd esdVar = mjaVar.o;
        xi7 xi7Var = new xi7(j3, mjaVar.b, esdVar.c, esdVar.o, j, j2, esdVar.b);
        ((lk9) this.y0).getClass();
        if ((iOException instanceof com.google.android.exoplayer2.ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException) || (iOException instanceof com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException)) {
            jMin = -9223372036854775807L;
            break;
        }
        int i2 = com.google.android.exoplayer2.upstream.DataSourceException.b;
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof com.google.android.exoplayer2.upstream.DataSourceException) && ((com.google.android.exoplayer2.upstream.DataSourceException) cause).a == 2008) {
                jMin = -9223372036854775807L;
                break;
            }
        }
        jMin = Math.min((i - 1) * 1000, 5000);
        boolean z = jMin == -9223372036854775807L;
        ((af8) this.z0).i(xi7Var, mjaVar.c, iOException, z);
        return z ? jj7.Y : jj7.q(jMin, false);
    }

    public f84(x3a x3aVar, mk9 mk9Var, bj6 bj6Var) {
        this.w0 = x3aVar;
        this.x0 = bj6Var;
        this.y0 = mk9Var;
    }
}
