package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.net.ProtocolException;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.protocol.HTTP;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes.dex */
public final class k1c implements lpf, npf {
    public static final List x = Collections.singletonList(vhb.HTTP_1_1);
    public final String a;
    public y0c b;
    public i1c c;
    public opf d;
    public ppf e;
    public final hee f;
    public String g;
    public b1c h;
    public long k;
    public boolean l;
    public String n;
    public boolean o;
    public int p;
    public boolean q;
    public final lac r;
    public final ple s;
    public final Random t;
    public final long u;
    public final long w;
    public mpf v = null;
    public final ArrayDeque i = new ArrayDeque();
    public final ArrayDeque j = new ArrayDeque();
    public int m = -1;

    public k1c(kee keeVar, lac lacVar, ple pleVar, Random random, long j, long j2) {
        this.r = lacVar;
        this.s = pleVar;
        this.t = random;
        this.u = j;
        this.w = j2;
        this.f = keeVar.f();
        String str = lacVar.c;
        if (!HttpGet.METHOD_NAME.equals(str)) {
            throw new IllegalArgumentException(rf0.h("Request must be GET: ", str).toString());
        }
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.a = s59.s(bArr).a();
    }

    public final void a(xbc xbcVar, pd pdVar) {
        int i = xbcVar.o;
        if (i != 101) {
            StringBuilder sb = new StringBuilder("Expected HTTP 101 response but was '");
            sb.append(i);
            sb.append(' ');
            throw new ProtocolException(me4.l(sb, xbcVar.c, '\''));
        }
        ye6 ye6Var = xbcVar.Y;
        String strA = ye6Var.a(HTTP.CONN_DIRECTIVE);
        if (strA == null) {
            strA = null;
        }
        if (!"Upgrade".equalsIgnoreCase(strA)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strA + '\'');
        }
        String strA2 = ye6Var.a("Upgrade");
        if (strA2 == null) {
            strA2 = null;
        }
        if (!"websocket".equalsIgnoreCase(strA2)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strA2 + '\'');
        }
        String strA3 = ye6Var.a("Sec-WebSocket-Accept");
        String str = strA3 != null ? strA3 : null;
        String strA4 = new uu0(MessageDigest.getInstance("SHA-1").digest(wn6.l(new StringBuilder(), this.a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").getBytes(e22.a))).a();
        if (!(!hhd.f(strA4, str))) {
            if (pdVar == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strA4 + "' but was '" + str + '\'');
    }

    public final boolean b(int i, String str) {
        String str2;
        synchronized (this) {
            uu0 uu0Var = null;
            try {
                if (i < 1000 || i >= 5000) {
                    str2 = "Code must be in range [1000,5000): " + i;
                } else if ((1004 > i || 1006 < i) && (1015 > i || 2999 < i)) {
                    str2 = null;
                } else {
                    str2 = "Code " + i + " is reserved and may not be used.";
                }
                if (str2 != null) {
                    throw new IllegalArgumentException(str2.toString());
                }
                if (str != null) {
                    uu0Var = new uu0(str.getBytes(e22.a));
                    uu0Var.b = str;
                    if (r1.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                }
                if (!this.o && !this.l) {
                    this.l = true;
                    this.j.add(new g1c(i, uu0Var));
                    f();
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    public final void c(Exception exc) {
        synchronized (this) {
            if (this.o) {
                return;
            }
            this.o = true;
            b1c b1cVar = this.h;
            this.h = null;
            opf opfVar = this.d;
            this.d = null;
            ppf ppfVar = this.e;
            this.e = null;
            this.f.e();
            try {
                eef eefVar = ((def) this.s.a).b;
                eefVar.q.n("handleWebSocketFailure");
                eefVar.n.onFailedByException(exc);
                eefVar.d();
            } finally {
                if (b1cVar != null) {
                    nze.c(b1cVar);
                }
                if (opfVar != null) {
                    nze.c(opfVar);
                }
                if (ppfVar != null) {
                    nze.c(ppfVar);
                }
            }
        }
    }

    public final void d(String str, b1c b1cVar) {
        mpf mpfVar = this.v;
        synchronized (this) {
            try {
                this.g = str;
                this.h = b1cVar;
                this.e = new ppf((u0c) b1cVar.b, this.t, mpfVar.a, mpfVar.c, this.w);
                this.c = new i1c(this);
                long j = this.u;
                if (j != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                    this.f.c(new wk6(str.concat(" ping"), nanos, this), nanos);
                }
                if (!this.j.isEmpty()) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.d = new opf((v0c) b1cVar.a, this, mpfVar.a, mpfVar.e);
    }

    public final void e() {
        while (this.m == -1) {
            opf opfVar = this.d;
            opfVar.n();
            if (!opfVar.X) {
                int i = opfVar.b;
                if (i != 1 && i != 2) {
                    byte[] bArr = nze.a;
                    throw new ProtocolException("Unknown opcode: ".concat(Integer.toHexString(i)));
                }
                while (!opfVar.a) {
                    long j = opfVar.c;
                    if (j > 0) {
                        opfVar.z0.Q(opfVar.w0, j);
                    }
                    if (opfVar.o) {
                        if (opfVar.Y) {
                            xo8 xo8Var = opfVar.x0;
                            if (xo8Var == null) {
                                xo8Var = new xo8(opfVar.C0, 1);
                                opfVar.x0 = xo8Var;
                            }
                            wr0 wr0Var = opfVar.w0;
                            wr0 wr0Var2 = xo8Var.b;
                            if (wr0Var2.b != 0) {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            boolean z = xo8Var.c;
                            Inflater inflater = (Inflater) xo8Var.o;
                            if (z) {
                                inflater.reset();
                            }
                            wr0Var2.t0(wr0Var);
                            wr0Var2.x0(65535);
                            long bytesRead = inflater.getBytesRead() + wr0Var2.b;
                            do {
                                ((yv6) xo8Var.X).a(wr0Var, Long.MAX_VALUE);
                            } while (inflater.getBytesRead() < bytesRead);
                        }
                        if (i == 1) {
                            npf npfVar = opfVar.A0;
                            String strP0 = opfVar.w0.p0();
                            eef eefVar = ((def) ((k1c) npfVar).s.a).b;
                            d4b d4bVar = eefVar.q;
                            if (((ywb) d4bVar.c).shouldHideSensitiveInformation()) {
                                ((xwb) d4bVar.b).log("OKWSSignaling", rf0.h(" <- ", am7.l(strP0)));
                            } else {
                                ((xwb) d4bVar.b).log("OKWSSignaling", " <- ".concat(strP0));
                            }
                            eefVar.n.onMessageReceived();
                            if (eefVar.r > 0) {
                                eefVar.d.removeMessages(2);
                                synchronized (eefVar.b) {
                                    try {
                                        if (eefVar.c != null) {
                                            eefVar.d.sendEmptyMessageDelayed(2, eefVar.r);
                                        }
                                    } finally {
                                    }
                                }
                            }
                            if (strP0.equals("ping")) {
                                synchronized (eefVar.b) {
                                    try {
                                        if (eefVar.c != null) {
                                            eefVar.j = SystemClock.elapsedRealtime();
                                            ((k1c) eefVar.c).g("pong");
                                        }
                                    } finally {
                                    }
                                }
                            } else {
                                try {
                                    JSONObject jSONObject = new JSONObject(strP0);
                                    String strOptString = jSONObject.optString("type", null);
                                    String strOptString2 = jSONObject.optString("error", null);
                                    if ("error".equals(strOptString) && "conversation-ended".equals(strOptString2)) {
                                        eefVar.b();
                                    }
                                    long jOptLong = jSONObject.optLong("stamp", 0L);
                                    if (jOptLong > 0) {
                                        synchronized (eefVar.b) {
                                            eefVar.l = Math.max(jOptLong, eefVar.l);
                                        }
                                    }
                                    lv1 lv1Var = eefVar.m;
                                    if (lv1Var != null) {
                                        ((mfd) lv1Var.b).f(jSONObject);
                                    }
                                    String strOptString3 = jSONObject.optString("notification", null);
                                    String strOptString4 = jSONObject.optString(ApiProtocol.KEY_ENDPOINT, null);
                                    if ("notification".equals(strOptString) && "connection".equals(strOptString3) && strOptString4 != null) {
                                        synchronized (eefVar.b) {
                                            eefVar.h = eef.c(Uri.parse(strOptString4).buildUpon(), eefVar.p);
                                        }
                                    }
                                } catch (JSONException e) {
                                    ((xwb) eefVar.q.b).reportException("OKWSSignaling", "ws.signaling.json", e);
                                } catch (Throwable th) {
                                    ((xwb) eefVar.q.b).reportException("OKWSSignaling", "ws.signaling.unexpected_throwable", th);
                                }
                            }
                        } else {
                            npf npfVar2 = opfVar.A0;
                            wr0 wr0Var3 = opfVar.w0;
                            wr0Var3.e(wr0Var3.b);
                            ((k1c) npfVar2).s.getClass();
                        }
                    } else {
                        while (!opfVar.a) {
                            opfVar.n();
                            if (!opfVar.X) {
                                break;
                            } else {
                                opfVar.m();
                            }
                        }
                        if (opfVar.b != 0) {
                            int i2 = opfVar.b;
                            byte[] bArr2 = nze.a;
                            throw new ProtocolException("Expected continuation opcode. Got: ".concat(Integer.toHexString(i2)));
                        }
                    }
                }
                throw new IOException("closed");
            }
            opfVar.m();
        }
    }

    public final void f() {
        byte[] bArr = nze.a;
        i1c i1cVar = this.c;
        if (i1cVar != null) {
            this.f.c(i1cVar, 0L);
        }
    }

    public final boolean g(String str) {
        uu0 uu0Var = new uu0(str.getBytes(e22.a));
        uu0Var.b = str;
        synchronized (this) {
            if (!this.o && !this.l) {
                long j = this.k;
                if (r1.length + j > 16777216) {
                    b(MultiFileUploader.MSG_TRY_UPLOAD_NEXT, null);
                    return false;
                }
                this.k = j + r1.length;
                this.j.add(new h1c(uu0Var));
                f();
                return true;
            }
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088 A[Catch: all -> 0x00a7, TryCatch #0 {all -> 0x00a7, blocks: (B:32:0x0083, B:33:0x0088, B:36:0x008e, B:37:0x0097, B:39:0x00a4, B:44:0x00ab, B:45:0x00ac, B:46:0x00ad, B:47:0x00b4, B:48:0x00b5, B:51:0x00bb, B:81:0x0131, B:83:0x0135, B:92:0x014b, B:93:0x014d, B:69:0x00e6, B:73:0x010b, B:74:0x0114, B:70:0x00fa, B:75:0x0115, B:77:0x011f, B:78:0x0126, B:94:0x014e, B:95:0x0155, B:96:0x0156, B:97:0x015b, B:80:0x012e, B:38:0x0098), top: B:107:0x007f, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013c A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0141 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0146 A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v2, types: [ppf] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k1c.h():boolean");
    }
}
