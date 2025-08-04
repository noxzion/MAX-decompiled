package defpackage;

/* loaded from: classes.dex */
public final class woe {
    public static final woe d = new woe(new uoe[0]);
    public static final String e;
    public final int a;
    public final e8c b;
    public int c;

    static {
        int i = oze.a;
        e = Integer.toString(0, 36);
    }

    public woe(uoe... uoeVarArr) {
        this.b = ws6.k(uoeVarArr);
        this.a = uoeVarArr.length;
        int i = 0;
        while (true) {
            e8c e8cVar = this.b;
            if (i >= e8cVar.size()) {
                return;
            }
            int i2 = i + 1;
            for (int i3 = i2; i3 < e8cVar.size(); i3++) {
                if (((uoe) e8cVar.get(i)).equals(e8cVar.get(i3))) {
                    ez3.B("", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final uoe a(int i) {
        return (uoe) this.b.get(i);
    }

    public final int b(uoe uoeVar) {
        int iIndexOf = this.b.indexOf(uoeVar);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || woe.class != obj.getClass()) {
            return false;
        }
        woe woeVar = (woe) obj;
        return this.a == woeVar.a && this.b.equals(woeVar.b);
    }

    public final int hashCode() {
        if (this.c == 0) {
            this.c = this.b.hashCode();
        }
        return this.c;
    }
}
