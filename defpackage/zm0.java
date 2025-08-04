package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.common.time.RealtimeSinceBootClock;

/* loaded from: classes.dex */
public final class zm0 implements ov0 {
    public final String a;
    public final hbc b;
    public final rfc c;
    public final gq6 d;
    public final ov0 e;
    public final String f;
    public Object g;
    public final int h;

    public zm0(String str, hbc hbcVar, rfc rfcVar, gq6 gq6Var, ov0 ov0Var, String str2) {
        this.a = str;
        this.b = hbcVar;
        this.c = rfcVar;
        this.d = gq6Var;
        this.e = ov0Var;
        this.f = str2;
        this.h = ((((gq6Var.hashCode() + ((rfcVar.hashCode() + (((str.hashCode() * 31) + (hbcVar != null ? hbcVar.hashCode() : 0)) * 31)) * 31)) * 31) + (ov0Var != null ? ov0Var.hashCode() : 0)) * 31) + (str2 != null ? str2.hashCode() : 0);
        RealtimeSinceBootClock.get().getClass();
        SystemClock.elapsedRealtime();
    }

    @Override // defpackage.ov0
    public final boolean a(Uri uri) {
        return h0e.R(this.a, uri.toString(), false);
    }

    @Override // defpackage.ov0
    public final boolean b() {
        return false;
    }

    @Override // defpackage.ov0
    public final String c() {
        return this.a;
    }

    @Override // defpackage.ov0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!zm0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        zm0 zm0Var = (zm0) obj;
        return hhd.f(this.a, zm0Var.a) && hhd.f(this.b, zm0Var.b) && hhd.f(this.c, zm0Var.c) && hhd.f(this.d, zm0Var.d) && hhd.f(this.e, zm0Var.e) && hhd.f(this.f, zm0Var.f);
    }

    @Override // defpackage.ov0
    public final int hashCode() {
        return this.h;
    }

    public final String toString() {
        return "BitmapMemoryCacheKey(sourceString=" + this.a + ", resizeOptions=" + this.b + ", rotationOptions=" + this.c + ", imageDecodeOptions=" + this.d + ", postprocessorCacheKey=" + this.e + ", postprocessorName=" + this.f + ")";
    }
}
