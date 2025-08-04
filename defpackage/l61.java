package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class l61 extends hhd {
    public final /* synthetic */ int e;
    public final List f;
    public final List g;

    public /* synthetic */ l61(int i, List list, List list2) {
        this.e = i;
        this.f = list;
        this.g = list2;
    }

    @Override // defpackage.hhd
    public final int B() {
        switch (this.e) {
        }
        return this.g.size();
    }

    @Override // defpackage.hhd
    public final int C() {
        switch (this.e) {
        }
        return this.f.size();
    }

    @Override // defpackage.hhd
    public final boolean e(int i, int i2) {
        switch (this.e) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            default:
                if (this.f.get(i) == this.g.get(i2)) {
                }
                break;
        }
        return hhd.f(this.f.get(i), this.g.get(i2));
    }

    @Override // defpackage.hhd
    public final boolean g(int i, int i2) {
        switch (this.e) {
            case 0:
                return ((h71) this.f.get(i)).c == ((h71) this.g.get(i2)).c;
            case 1:
                return ((bg3) this.f.get(i)).a == ((bg3) this.g.get(i2)).a;
            case 2:
                return hhd.f(((dr5) this.f.get(i)).a, ((dr5) this.g.get(i2)).a);
            default:
                return ((l87) this.f.get(i)).c == ((l87) this.g.get(i2)).c;
        }
    }
}
