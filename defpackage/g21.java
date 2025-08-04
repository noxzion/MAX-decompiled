package defpackage;

import android.graphics.Point;
import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class g21 {
    public final Bundle a;
    public final List b;
    public final Map c;
    public final Point d;

    public g21(Bundle bundle, lg7 lg7Var, LinkedHashMap linkedHashMap, Point point) {
        this.a = bundle;
        this.b = lg7Var;
        this.c = linkedHashMap;
        this.d = point;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g21)) {
            return false;
        }
        g21 g21Var = (g21) obj;
        return hhd.f(this.a, g21Var.a) && hhd.f(this.b, g21Var.b) && hhd.f(this.c, g21Var.c) && hhd.f(this.d, g21Var.d);
    }

    public final int hashCode() {
        Bundle bundle = this.a;
        int iHashCode = (this.c.hashCode() + c3d.f(this.b, (bundle == null ? 0 : bundle.hashCode()) * 31, 31)) * 31;
        Point point = this.d;
        return iHashCode + (point != null ? point.hashCode() : 0);
    }

    public final String toString() {
        return "CallContextMenuInfo(bundle=" + this.a + ", actions=" + this.b + ", statParam=" + this.c + ", anchor=" + this.d + ")";
    }
}
