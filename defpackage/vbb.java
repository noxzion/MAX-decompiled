package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class vbb extends ncb {
    public final List a;
    public final List b;
    public final boolean c;

    public vbb(List list, List list2, boolean z) {
        this.a = list;
        this.b = list2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vbb)) {
            return false;
        }
        vbb vbbVar = (vbb) obj;
        return hhd.f(this.a, vbbVar.a) && hhd.f(this.b, vbbVar.b) && this.c == vbbVar.c;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 1;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + c3d.f(this.b, this.a.hashCode() * 31, 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ButtonsStack(buttons=");
        sb.append(this.a);
        sb.append(", contextMenuButtons=");
        sb.append(this.b);
        sb.append(", isMoreButtonEnabled=");
        return hr1.j(sb, this.c, ")");
    }
}
