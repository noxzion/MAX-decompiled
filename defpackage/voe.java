package defpackage;

/* loaded from: classes.dex */
public final class voe implements lt0 {
    public static final voe o = new voe(new toe[0]);
    public final int a;
    public final e8c b;
    public int c;

    public voe(toe... toeVarArr) {
        this.b = ws6.k(toeVarArr);
        this.a = toeVarArr.length;
        int i = 0;
        while (true) {
            e8c e8cVar = this.b;
            if (i >= e8cVar.size()) {
                return;
            }
            int i2 = i + 1;
            for (int i3 = i2; i3 < e8cVar.size(); i3++) {
                if (((toe) e8cVar.get(i)).equals(e8cVar.get(i3))) {
                    oyb.u(new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final toe a(int i) {
        return (toe) this.b.get(i);
    }

    public final int b(toe toeVar) {
        int iIndexOf = this.b.indexOf(toeVar);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || voe.class != obj.getClass()) {
            return false;
        }
        voe voeVar = (voe) obj;
        return this.a == voeVar.a && this.b.equals(voeVar.b);
    }

    public final int hashCode() {
        if (this.c == 0) {
            this.c = this.b.hashCode();
        }
        return this.c;
    }
}
