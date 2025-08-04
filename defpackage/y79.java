package defpackage;

import android.net.Uri;
import java.util.List;

/* loaded from: classes2.dex */
public class y79 extends jj0 {
    public final List j;

    public y79(String str, List list, long j, long j2, long j3, xx xxVar, boolean z, int i, int i2) {
        super(i, i2, j2, j, j3, xxVar, str, false, z);
        this.j = list;
    }

    @Override // defpackage.jj0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && super.equals(obj)) {
            return this.j.equals(((y79) obj).j);
        }
        return false;
    }

    @Override // defpackage.u2f
    public final int getHeight() {
        List list = this.j;
        if (list.isEmpty()) {
            return 0;
        }
        return ((w79) list.get(0)).c;
    }

    @Override // defpackage.u2f
    public final int getWidth() {
        List list = this.j;
        if (list.isEmpty()) {
            return 0;
        }
        return ((w79) list.get(0)).b;
    }

    @Override // defpackage.jj0
    public int hashCode() {
        return this.j.hashCode() + (super.hashCode() * 31);
    }

    @Override // defpackage.u2f
    public final int j() {
        return 2;
    }

    @Override // defpackage.u2f
    public final Uri l() {
        return Uri.parse(((w79) this.j.get(0)).a);
    }

    public y79(long j, long j2, List list, boolean z) {
        this(null, list, j, j2, 0L, null, z, -1, -1);
    }
}
