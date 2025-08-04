package defpackage;

import android.text.Layout;

/* loaded from: classes2.dex */
public final class pc5 implements rz {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final Layout e;
    public final kc5 f;
    public final mge g;
    public final String h;
    public final oc5 i;
    public final int j;
    public final tp6 k;
    public final q1f l;
    public final boolean m;
    public final zqd n;

    public pc5(long j, long j2, String str, String str2, Layout layout, kc5 kc5Var, mge mgeVar, String str3, oc5 oc5Var, int i, tp6 tp6Var, q1f q1fVar, boolean z, grd grdVar) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = layout;
        this.f = kc5Var;
        this.g = mgeVar;
        this.h = str3;
        this.i = oc5Var;
        this.j = i;
        this.k = tp6Var;
        this.l = q1fVar;
        this.m = z;
        this.n = grdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pc5)) {
            return false;
        }
        pc5 pc5Var = (pc5) obj;
        return this.b == pc5Var.b && this.a == pc5Var.a && hhd.f(this.c, pc5Var.c) && hhd.f(this.d, pc5Var.d) && hhd.f(this.e, pc5Var.e) && this.f == pc5Var.f && hhd.f(this.g, pc5Var.g) && hhd.f(this.h, pc5Var.h) && this.j == pc5Var.j && hhd.f(this.k, pc5Var.k) && hhd.f(this.l, pc5Var.l) && this.m == pc5Var.m && hhd.f(this.i, pc5Var.i);
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + ((this.e.hashCode() + me4.d(me4.d(sxe.m(Long.hashCode(this.b) * 31, 31, this.a), 31, this.c), 31, this.d)) * 31)) * 31;
        mge mgeVar = this.g;
        int iHashCode2 = (iHashCode + (mgeVar != null ? mgeVar.hashCode() : 0)) * 31;
        String str = this.h;
        int iH = us8.h(this.j, (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31);
        tp6 tp6Var = this.k;
        int iHashCode3 = (iH + (tp6Var != null ? tp6Var.hashCode() : 0)) * 31;
        q1f q1fVar = this.l;
        int iF = th2.f((iHashCode3 + (q1fVar != null ? q1fVar.hashCode() : 0)) * 31, 31, this.m);
        oc5 oc5Var = this.i;
        return iF + (oc5Var != null ? oc5Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileAttachModel(fileId=");
        sb.append(this.a);
        sb.append(", messageId=");
        sb.append(this.b);
        sb.append(", attachLocalId=");
        sb.append(this.c);
        sb.append(", fileName=");
        sb.append(this.d);
        sb.append(", fileNameLayout=");
        sb.append(this.e);
        sb.append(", extension=");
        sb.append(this.f);
        sb.append(", size=");
        sb.append(this.g);
        sb.append(", localPath=");
        sb.append(this.h);
        sb.append(", state=");
        sb.append(this.i);
        sb.append(", type=");
        int i = this.j;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "UNKNOWN" : "GIF" : "VIDEO" : "PHOTO");
        sb.append(", imageAttachConfig=");
        sb.append(this.k);
        sb.append(", videoAttachConfig=");
        sb.append(this.l);
        sb.append(", hasText=");
        sb.append(this.m);
        sb.append(", stateFlow=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }
}
