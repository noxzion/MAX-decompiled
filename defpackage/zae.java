package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidContentTypeException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.http.protocol.HTTP;

/* loaded from: classes2.dex */
public final class zae implements ul6 {
    public static final AtomicReference B0 = new AtomicReference();
    public long A0;
    public xz3 X;
    public xbc Y;
    public lac Z;
    public final String a;
    public final HashMap b;
    public final ex0 c;
    public final bqe o;
    public boolean w0;
    public long x0;
    public long y0;
    public long z0;

    public zae(ex0 ex0Var, String str, bqe bqeVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.a = str;
        this.o = bqeVar;
        this.b = new HashMap();
        this.c = ex0Var;
    }

    @Override // defpackage.oz3
    public final long N(xz3 xz3Var) throws IOException {
        sm6 sm6VarB;
        this.X = xz3Var;
        long j = 0;
        this.A0 = 0L;
        this.z0 = 0L;
        long j2 = xz3Var.f;
        long j3 = xz3Var.g;
        boolean z = (xz3Var.i & 1) != 0;
        String string = xz3Var.a.toString();
        try {
            u93 u93Var = new u93();
            u93Var.j(null, string);
            sm6VarB = u93Var.b();
        } catch (IllegalArgumentException unused) {
            sm6VarB = null;
        }
        s86 s86Var = new s86();
        s86Var.a = sm6VarB;
        s86Var.p(UUID.randomUUID().toString());
        synchronized (this.b) {
            try {
                for (Map.Entry entry : this.b.entrySet()) {
                    s86Var.g((String) entry.getKey(), (String) entry.getValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        long j4 = -1;
        if (j2 != 0 || j3 != -1) {
            long jMax = Math.max(0L, j2);
            long j5 = j3 != -1 ? (j3 + jMax) - 1 : jMax;
            if (jMax < j5) {
                StringBuilder sbK = hr1.k(jMax, "bytes=", "-");
                sbK.append(j5);
                ((xe6) s86Var.c).f("Range", sbK.toString());
            }
        }
        ((xe6) s86Var.c).f(HTTP.USER_AGENT, this.a);
        if (!z) {
            ((xe6) s86Var.c).f("Accept-Encoding", HTTP.IDENTITY_CODING);
        }
        lac lacVarJ = s86Var.j();
        this.Z = lacVarJ;
        try {
            xbc xbcVarF = ((qw9) this.c).b(lacVarJ).f();
            this.Y = xbcVarF;
            int i = xbcVarF.o;
            if (!xbcVarF.m()) {
                ye6 ye6Var = this.Z.d;
                ye6Var.getClass();
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                int size = ye6Var.size();
                for (int i2 = 0; i2 < size; i2++) {
                    String strB = ye6Var.b(i2);
                    Locale locale = Locale.US;
                    if (strB == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String lowerCase = strB.toLowerCase(locale);
                    List arrayList = (List) treeMap.get(lowerCase);
                    if (arrayList == null) {
                        arrayList = new ArrayList(2);
                        treeMap.put(lowerCase, arrayList);
                    }
                    arrayList.add(ye6Var.d(i2));
                }
                nze.c(this.Y.Z);
                this.Y = null;
                int i3 = mze.a;
                throw new HttpDataSource$InvalidResponseCodeException(i, null, null, treeMap, xz3Var);
            }
            String str = this.Y.Z.o().a;
            if (str.isEmpty()) {
                nze.c(this.Y.Z);
                this.Y = null;
                throw new HttpDataSource$InvalidContentTypeException(str, xz3Var);
            }
            if (i == 200) {
                long j6 = xz3Var.f;
                if (j6 != 0) {
                    j = j6;
                }
            }
            this.x0 = j;
            if ((xz3Var.i & 1) == 0) {
                long jN = this.Y.Z.n();
                long j7 = xz3Var.g;
                if (j7 != -1) {
                    j4 = j7;
                } else if (jN != -1) {
                    j4 = jN - this.x0;
                }
                this.y0 = j4;
            } else {
                this.y0 = xz3Var.g;
            }
            this.w0 = true;
            bqe bqeVar = this.o;
            if (bqeVar != null) {
                ((f54) bqeVar).g(xz3Var, true);
            }
            return this.y0;
        } catch (IOException e) {
            throw new HttpDataSource$HttpDataSourceException("Unable to connect to " + xz3Var.a.toString(), e, xz3Var, 2000);
        }
    }

    @Override // defpackage.oz3
    public final void O(bqe bqeVar) {
    }

    @Override // defpackage.oz3
    public final Map a() {
        return Collections.emptyMap();
    }

    public final int b(int i, byte[] bArr, int i2) throws IOException {
        long j = this.y0;
        if (j != -1) {
            i2 = (int) Math.min(i2, j - this.A0);
        }
        if (i2 == 0) {
            return -1;
        }
        int i3 = this.Y.Z.m().read(bArr, i, i2);
        if (i3 == -1) {
            long j2 = this.y0;
            if (j2 == -1 || j2 == this.A0) {
                return -1;
            }
            throw new EOFException();
        }
        this.A0 += i3;
        bqe bqeVar = this.o;
        if (bqeVar != null) {
            ((f54) bqeVar).e(this.X, true, i3);
        }
        return i3;
    }

    public final void c() throws IOException {
        if (this.z0 == this.x0) {
            return;
        }
        AtomicReference atomicReference = B0;
        byte[] bArr = (byte[]) atomicReference.getAndSet(null);
        if (bArr == null) {
            bArr = new byte[4096];
        }
        while (true) {
            long j = this.z0;
            long j2 = this.x0;
            if (j == j2) {
                atomicReference.set(bArr);
                return;
            }
            int i = this.Y.Z.m().read(bArr, 0, (int) Math.min(j2 - j, bArr.length));
            if (Thread.interrupted()) {
                throw new InterruptedIOException();
            }
            if (i == -1) {
                throw new EOFException();
            }
            this.z0 += i;
            bqe bqeVar = this.o;
            if (bqeVar != null) {
                ((f54) bqeVar).e(this.X, true, i);
            }
        }
    }

    @Override // defpackage.oz3
    public final void close() throws IOException {
        if (this.w0) {
            this.w0 = false;
            bqe bqeVar = this.o;
            if (bqeVar != null) {
                ((f54) bqeVar).f(this.X, true);
            }
            nze.c(this.Y.Z);
            this.Y = null;
        }
    }

    @Override // defpackage.oz3
    public final Uri getUri() {
        lac lacVar = this.Z;
        if (lacVar == null) {
            return null;
        }
        return Uri.parse(lacVar.b.i);
    }

    @Override // defpackage.iz3
    public final int read(byte[] bArr, int i, int i2) throws HttpDataSource$HttpDataSourceException {
        try {
            c();
            return b(i, bArr, i2);
        } catch (IOException e) {
            throw HttpDataSource$HttpDataSourceException.b(e, this.X, 2);
        }
    }
}
