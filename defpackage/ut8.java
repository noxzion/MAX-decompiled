package defpackage;

import android.view.MotionEvent;

/* loaded from: classes2.dex */
public final class ut8 {
    public final z2c a;
    public final MotionEvent b;

    public ut8(z2c z2cVar, MotionEvent motionEvent) {
        this.a = z2cVar;
        this.b = motionEvent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut8)) {
            return false;
        }
        ut8 ut8Var = (ut8) obj;
        return this.a == ut8Var.a && hhd.f(this.b, ut8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RecordControlMotionEvent(type=" + this.a + ", motionEvent=" + this.b + ")";
    }
}
