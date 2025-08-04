package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class a90 extends dw3 {
    public final Context a;
    public final eye b;
    public final eye c;
    public final String d;

    public a90(Context context, eye eyeVar, eye eyeVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.a = context;
        if (eyeVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.b = eyeVar;
        if (eyeVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.c = eyeVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dw3)) {
            return false;
        }
        dw3 dw3Var = (dw3) obj;
        if (this.a.equals(((a90) dw3Var).a)) {
            a90 a90Var = (a90) dw3Var;
            if (this.b.equals(a90Var.b) && this.c.equals(a90Var.c) && this.d.equals(a90Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return wn6.l(sb, this.d, "}");
    }
}
