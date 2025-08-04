package defpackage;

import android.net.Uri;
import java.io.File;
import org.apache.commons.logging.LogFactory;

/* loaded from: classes.dex */
public final class tr6 {
    public final rr6 a;
    public final Uri b;
    public final int c;
    public File d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final gq6 h;
    public final hbc i;
    public final rfc j;
    public final u3b k;
    public final sr6 l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final Boolean p;
    public final k1b q;
    public final tac r;
    public final Boolean s;
    public final vl4 t;
    public final String u;
    public final int v;

    public tr6(ur6 ur6Var) {
        this.a = ur6Var.g;
        Uri uri = ur6Var.a;
        this.b = uri;
        int i = -1;
        if (uri != null) {
            if (fye.e(uri)) {
                i = 0;
            } else if (uri.getPath() != null && "file".equals(fye.b(uri))) {
                String strA = sh8.a(uri.getPath());
                i = strA != null ? p0e.Q(strA, "video/", false) : false ? 2 : 3;
            } else if ("content".equals(fye.b(uri))) {
                i = 4;
            } else if ("asset".equals(fye.b(uri))) {
                i = 5;
            } else if ("res".equals(fye.b(uri))) {
                i = 6;
            } else if ("data".equals(uri.getScheme())) {
                i = 7;
            } else if ("android.resource".equals(fye.b(uri))) {
                i = 8;
            }
        }
        this.c = i;
        this.e = ur6Var.h;
        this.f = ur6Var.i;
        this.g = ur6Var.j;
        this.h = ur6Var.f;
        this.i = ur6Var.d;
        rfc rfcVar = ur6Var.e;
        this.j = rfcVar == null ? rfc.b : rfcVar;
        ur6Var.getClass();
        this.k = ur6Var.k;
        this.l = ur6Var.b;
        boolean z = (ur6Var.c & 48) == 0 && (fye.e(ur6Var.a) || ur6.c(ur6Var.a));
        this.n = z;
        int i2 = ur6Var.c;
        this.m = !z ? i2 | 48 : i2;
        this.o = (i2 & 15) == 0;
        this.p = ur6Var.m;
        this.q = ur6Var.l;
        this.r = ur6Var.n;
        this.s = ur6Var.o;
        this.t = ur6Var.p;
        this.v = ur6Var.q;
        this.u = ur6Var.r;
    }

    public static tr6 a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return ur6.d(uri).a();
    }

    public static tr6 b(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return a(Uri.parse(str));
    }

    public final synchronized File c() {
        try {
            if (this.d == null) {
                this.b.getPath().getClass();
                this.d = new File(this.b.getPath());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.d;
    }

    public final boolean d(int i) {
        return (this.m & i) == 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tr6)) {
            return false;
        }
        tr6 tr6Var = (tr6) obj;
        if (this.f != tr6Var.f || this.n != tr6Var.n || this.o != tr6Var.o || !at7.o(this.b, tr6Var.b) || !at7.o(this.a, tr6Var.a) || !at7.o(this.u, tr6Var.u) || !at7.o(this.d, tr6Var.d)) {
            return false;
        }
        tr6Var.getClass();
        if (!at7.o(null, null) || !at7.o(this.h, tr6Var.h) || !at7.o(this.i, tr6Var.i) || !at7.o(this.k, tr6Var.k) || !at7.o(this.l, tr6Var.l) || !at7.o(Integer.valueOf(this.m), Integer.valueOf(tr6Var.m)) || !at7.o(this.p, tr6Var.p) || !at7.o(this.s, tr6Var.s) || !at7.o(this.t, tr6Var.t) || !at7.o(this.j, tr6Var.j) || this.g != tr6Var.g) {
            return false;
        }
        k1b k1bVar = this.q;
        ov0 ov0VarB = k1bVar != null ? k1bVar.b() : null;
        k1b k1bVar2 = tr6Var.q;
        return at7.o(ov0VarB, k1bVar2 != null ? k1bVar2.b() : null) && this.v == tr6Var.v;
    }

    public final int hashCode() {
        k1b k1bVar = this.q;
        return js.i(js.i(js.i(js.i(js.i(js.i(js.i(js.i(js.i(js.i(js.i(js.i(js.i(js.i(js.i(js.i(js.i(js.i(0, this.a), this.b), Boolean.valueOf(this.f)), null), this.k), this.l), Integer.valueOf(this.m)), Boolean.valueOf(this.n)), Boolean.valueOf(this.o)), this.h), this.p), this.i), this.j), k1bVar != null ? k1bVar.b() : null), this.s), this.t), Integer.valueOf(this.v)), Boolean.valueOf(this.g));
    }

    public final String toString() {
        jg8 jg8VarX = at7.X(this);
        jg8VarX.h(this.b, "uri");
        jg8VarX.h(this.a, "cacheChoice");
        jg8VarX.h(this.h, "decodeOptions");
        jg8VarX.h(this.q, "postprocessor");
        jg8VarX.h(this.k, LogFactory.PRIORITY_KEY);
        jg8VarX.h(this.i, "resizeOptions");
        jg8VarX.h(this.j, "rotationOptions");
        jg8VarX.h(null, "bytesRange");
        jg8VarX.h(this.s, "resizingAllowedOverride");
        jg8VarX.h(this.t, "downsampleOverride");
        jg8VarX.g("progressiveRenderingEnabled", this.e);
        jg8VarX.g("localThumbnailPreviewsEnabled", this.f);
        jg8VarX.g("loadThumbnailOnly", this.g);
        jg8VarX.h(this.l, "lowestPermittedRequestLevel");
        jg8VarX.f(this.m, "cachesDisabled");
        jg8VarX.g("isDiskCacheEnabled", this.n);
        jg8VarX.g("isMemoryCacheEnabled", this.o);
        jg8VarX.h(this.p, "decodePrefetches");
        jg8VarX.f(this.v, "delayMs");
        return jg8VarX.toString();
    }
}
