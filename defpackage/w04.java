package defpackage;

import java.util.Collection;

/* loaded from: classes2.dex */
public final class w04 extends urd {
    public static final w04 k = new w04(0);
    public static final w04 l = new w04(1);
    public static final w04 m = new w04(2);
    public static final w04 n = new w04(3);
    public final /* synthetic */ int j;

    public /* synthetic */ w04(int i) {
        this.j = i;
    }

    @Override // defpackage.urd
    public final boolean c(Object obj, Object obj2) {
        switch (this.j) {
            case 0:
                return ((v04) obj).equals((v04) obj2);
            case 1:
                return ((i56) obj).equals((i56) obj2);
            case 2:
                return ((zie) obj).equals((zie) obj2);
            case 3:
                return ((qwc) obj).equals((qwc) obj2);
            case 4:
                return ((k68) obj).equals((k68) obj2);
            case 5:
                return ((un3) obj).equals((un3) obj2);
            case 6:
                sz9 sz9Var = (sz9) obj;
                sz9 sz9Var2 = (sz9) obj2;
                return hhd.f(sz9Var.a, sz9Var2.a) && hhd.f(sz9Var.d, sz9Var2.d) && p0e.J(sz9Var.b, sz9Var2.b);
            case 7:
                return false;
            case 8:
                nrc nrcVar = (nrc) obj;
                nrc nrcVar2 = (nrc) obj2;
                if (new bs((Collection) nrcVar.b).equals(new bs((Collection) nrcVar2.b))) {
                    return nrcVar.k(nrcVar2);
                }
                return false;
            default:
                return ((pg7) obj).t((pg7) obj2);
        }
    }

    @Override // defpackage.urd
    public final boolean d(Object obj, Object obj2) {
        switch (this.j) {
            case 0:
                return ((v04) obj).a == ((v04) obj2).a;
            case 1:
                return hhd.f(((i56) obj).a(), ((i56) obj2).a());
            case 2:
                return ((zie) obj).a == ((zie) obj2).a;
            case 3:
                return ((qwc) obj).a.a == ((qwc) obj2).a.a;
            case 4:
                return ((k68) obj).g((k68) obj2);
            case 5:
                return ((un3) obj).a == ((un3) obj2).a;
            case 6:
                return hhd.f(((sz9) obj).a, ((sz9) obj2).a);
            case 7:
                return false;
            case 8:
                nrc nrcVar = (nrc) obj;
                nrc nrcVar2 = (nrc) obj2;
                if (nrcVar.a != nrcVar2.a) {
                    return false;
                }
                return nrcVar.m(nrcVar2);
            default:
                return ((pg7) obj).g((pg7) obj2);
        }
    }

    @Override // defpackage.urd
    public Object s(Object obj, Object obj2) {
        switch (this.j) {
            case 9:
                return ((pg7) obj).n((pg7) obj2);
            default:
                return super.s(obj, obj2);
        }
    }
}
