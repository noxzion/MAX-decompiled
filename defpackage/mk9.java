package defpackage;

import android.net.Uri;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import com.google.android.gms.tasks.Task;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import ru.ok.android.api.http.NoHttpApiEndpointException;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;

/* loaded from: classes.dex */
public final class mk9 implements i0b, j26, i13, rl6, x89, bia, cr3 {
    public static mk9 b;
    public final /* synthetic */ int a;
    public static final mk9 c = new mk9(1);
    public static final mk9 o = new mk9(2);
    public static final mk9 X = new mk9(4);
    public static final float[] Y = new float[8];
    public static final /* synthetic */ mk9 Z = new mk9(19);

    public /* synthetic */ mk9(int i) {
        this.a = i;
    }

    public static final boolean c(int i) {
        int i2 = hye.b;
        char c2 = (char) i;
        return ('a' <= c2 && c2 < '{') || ('A' <= c2 && c2 < '[') || (('0' <= c2 && c2 < ':') || c2 == '-' || c2 == '_' || c2 == '.' || c2 == '~');
    }

    public static void d(EventItemsMap eventItemsMap, iw1 iw1Var) {
        eventItemsMap.set("local_connection_type", iw1Var.b);
        eventItemsMap.set("remote_connection_type", iw1Var.e);
        eventItemsMap.set("local_address", iw1Var.d);
        eventItemsMap.set("remote_address", iw1Var.g);
        Integer numValueOf = null;
        String str = iw1Var.h;
        if (str != null) {
            Float fValueOf = xnc.a.a(str) ? Float.valueOf(Float.parseFloat(str)) : null;
            if (fValueOf != null) {
                numValueOf = Integer.valueOf((int) fValueOf.floatValue());
            }
        }
        eventItemsMap.set("rtt", numValueOf);
        eventItemsMap.set("transport", iw1Var.i);
    }

    public static mz e(o10 o10Var, long j, long j2, Uri uri, boolean z) {
        if (o10Var.f()) {
            return new mz(o10Var, o10Var.b, j, j2, uri);
        }
        if (!o10Var.i()) {
            return null;
        }
        n10 n10Var = o10Var.d;
        return new mz(o10Var, n10Var, n10Var.b, j, j2, uri, z);
    }

    public static /* synthetic */ mz g(o10 o10Var, long j, long j2, boolean z, int i) {
        if ((i & 16) != 0) {
            z = false;
        }
        return e(o10Var, j, j2, null, z);
    }

    public static be5 h(String str, String str2) {
        return new be5(str, 1, str2.getBytes(e22.a));
    }

    public static sz0 i(nv4 nv4Var, wi7 wi7Var) {
        int i;
        IOException iOException = wi7Var.a;
        if (!(iOException instanceof HttpDataSource$InvalidResponseCodeException) || ((i = ((HttpDataSource$InvalidResponseCodeException) iOException).o) != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503)) {
            return null;
        }
        if (nv4Var.a(1)) {
            return new sz0(1, 3, 300000L);
        }
        if (nv4Var.a(2)) {
            return new sz0(2, 3, 60000L);
        }
        return null;
    }

    public static synchronized mk9 j() {
        try {
            if (b == null) {
                b = new mk9(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public static long m(wi7 wi7Var) {
        Throwable cause = wi7Var.a;
        if (!(cause instanceof ParserException) && !(cause instanceof FileNotFoundException) && !(cause instanceof HttpDataSource$CleartextNotPermittedException) && !(cause instanceof Loader$UnexpectedLoaderException)) {
            int i = DataSourceException.b;
            while (cause != null) {
                if (!(cause instanceof DataSourceException) || ((DataSourceException) cause).a != 2008) {
                    cause = cause.getCause();
                }
            }
            return Math.min((wi7Var.b - 1) * 1000, 5000);
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.bia
    public double a(double d, double d2, double d3, boolean z) {
        return 1.0d;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 1:
                return (qmc) ((nbe) ((mbe) y93.g.getValue())).e.getValue();
            default:
                List list = (List) obj;
                return list.isEmpty() ? hx7.a : ax7.e(list);
        }
    }

    @Override // defpackage.bia
    public void b(double d) {
    }

    @Override // defpackage.x89
    public Object f(ws8 ws8Var) {
        return jjd.M(ws8Var);
    }

    public int k(int i) {
        return i == 7 ? 6 : 3;
    }

    @Override // defpackage.cr3
    public /* synthetic */ Object l(Task task) {
        qe4 qe4Var = l0g.A0;
        return null;
    }

    @Override // defpackage.i13
    public lbe q(ws8 ws8Var) {
        int iK;
        String strM;
        if (!ws8Var.m()) {
            return null;
        }
        try {
            iK = jjd.K(ws8Var);
        } catch (Throwable th) {
            udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th);
            Iterator it = uzc.a.iterator();
            while (it.hasNext()) {
                ((ny9) it.next()).getClass();
                ny9.a(th);
            }
            int iT = hr1.t(m4b.a);
            if (iT != 0) {
                if (iT != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                throw th;
            }
            iK = 0;
        }
        Long lValueOf = null;
        for (int i = 0; i < iK; i++) {
            try {
                strM = jjd.M(ws8Var);
            } catch (Throwable th2) {
                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th2);
                Iterator it2 = uzc.a.iterator();
                while (it2.hasNext()) {
                    ((ny9) it2.next()).getClass();
                    ny9.a(th2);
                }
                int iT2 = hr1.t(m4b.a);
                if (iT2 != 0) {
                    if (iT2 != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw th2;
                }
                strM = null;
            }
            if (strM != null) {
                if (strM.equals("timestamp")) {
                    long J = 0;
                    try {
                        J = jjd.J(ws8Var, 0L);
                    } catch (Throwable th3) {
                        udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th3);
                        Iterator it3 = uzc.a.iterator();
                        while (it3.hasNext()) {
                            ((ny9) it3.next()).getClass();
                            ny9.a(th3);
                        }
                        int iT3 = hr1.t(m4b.a);
                        if (iT3 != 0) {
                            if (iT3 != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw th3;
                        }
                    }
                    lValueOf = Long.valueOf(J);
                } else {
                    try {
                        ws8Var.z();
                    } catch (Throwable th4) {
                        udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th4);
                        Iterator it4 = uzc.a.iterator();
                        while (it4.hasNext()) {
                            ((ny9) it4.next()).getClass();
                            ny9.a(th4);
                        }
                        int iT4 = hr1.t(m4b.a);
                        if (iT4 != 0) {
                            if (iT4 != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw th4;
                        }
                    }
                }
            }
        }
        return new e9c(lValueOf);
    }

    @Override // defpackage.bia
    public void reset() {
    }

    @Override // defpackage.rl6
    public Uri u(String str) {
        if (!str.equals("api")) {
            throw new NoHttpApiEndpointException(str);
        }
        Uri uri = sl.a;
        return sl.a;
    }
}
