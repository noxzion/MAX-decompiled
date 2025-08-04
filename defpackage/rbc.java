package defpackage;

import android.content.res.Resources;
import java.util.Objects;

/* loaded from: classes.dex */
public final class rbc {
    public final Resources a;
    public final Resources.Theme b;

    public rbc(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rbc.class != obj.getClass()) {
            return false;
        }
        rbc rbcVar = (rbc) obj;
        return this.a.equals(rbcVar.a) && Objects.equals(this.b, rbcVar.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
