package defpackage;

import android.content.Intent;

/* loaded from: classes2.dex */
public final class g8 {
    public final int a;
    public final int b;
    public final Intent c;

    public g8(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g8)) {
            return false;
        }
        g8 g8Var = (g8) obj;
        return this.a == g8Var.a && this.b == g8Var.b && hhd.f(this.c, g8Var.c);
    }

    public final int hashCode() {
        int iD = c3d.d(this.b, Integer.hashCode(this.a) * 31, 31);
        Intent intent = this.c;
        return iD + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        return "ActivityResult(requestCode=" + this.a + ", resultCode=" + this.b + ", data=" + this.c + ")";
    }
}
