package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class wza implements syc, gw0 {
    public final String a;
    public final t66 b;
    public final int c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final t97 i;
    public final t97 j;
    public final t97 k;

    public wza(String str, t66 t66Var, int i) {
        this.a = str;
        this.b = t66Var;
        this.c = i;
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.g = new boolean[i3];
        this.h = iw4.a;
        final int i4 = 0;
        this.i = ez3.O(2, new s16(this) { // from class: vza
            public final /* synthetic */ wza b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        t66 t66Var2 = this.b.b;
                        return t66Var2 != null ? t66Var2.c() : gwf.b;
                    case 1:
                        return ete.q(this.b.b != null ? new ArrayList(0) : null);
                    default:
                        wza wzaVar = this.b;
                        return Integer.valueOf(vx3.x(wzaVar, (syc[]) wzaVar.j.getValue()));
                }
            }
        });
        final int i5 = 1;
        this.j = ez3.O(2, new s16(this) { // from class: vza
            public final /* synthetic */ wza b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        t66 t66Var2 = this.b.b;
                        return t66Var2 != null ? t66Var2.c() : gwf.b;
                    case 1:
                        return ete.q(this.b.b != null ? new ArrayList(0) : null);
                    default:
                        wza wzaVar = this.b;
                        return Integer.valueOf(vx3.x(wzaVar, (syc[]) wzaVar.j.getValue()));
                }
            }
        });
        final int i6 = 2;
        this.k = ez3.O(2, new s16(this) { // from class: vza
            public final /* synthetic */ wza b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        t66 t66Var2 = this.b.b;
                        return t66Var2 != null ? t66Var2.c() : gwf.b;
                    case 1:
                        return ete.q(this.b.b != null ? new ArrayList(0) : null);
                    default:
                        wza wzaVar = this.b;
                        return Integer.valueOf(vx3.x(wzaVar, (syc[]) wzaVar.j.getValue()));
                }
            }
        });
    }

    @Override // defpackage.syc
    public final String a() {
        return this.a;
    }

    @Override // defpackage.gw0
    public final Set b() {
        return this.h.keySet();
    }

    @Override // defpackage.syc
    public final boolean c() {
        return false;
    }

    @Override // defpackage.syc
    public final int d(String str) {
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.syc
    public d8 e() {
        return t0e.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wza) {
            syc sycVar = (syc) obj;
            if (hhd.f(this.a, sycVar.a()) && Arrays.equals((syc[]) this.j.getValue(), (syc[]) ((wza) obj).j.getValue())) {
                int iF = sycVar.f();
                int i = this.c;
                if (i == iF) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (hhd.f(i(i2).a(), sycVar.i(i2).a()) && hhd.f(i(i2).e(), sycVar.i(i2).e())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.syc
    public final int f() {
        return this.c;
    }

    @Override // defpackage.syc
    public final String g(int i) {
        return this.e[i];
    }

    @Override // defpackage.syc
    public final List getAnnotations() {
        return hw4.a;
    }

    @Override // defpackage.syc
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? hw4.a : list;
    }

    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // defpackage.syc
    public syc i(int i) {
        return ((l77[]) this.i.getValue())[i].d();
    }

    @Override // defpackage.syc
    public boolean isInline() {
        return false;
    }

    @Override // defpackage.syc
    public final boolean j(int i) {
        return this.g[i];
    }

    public final void k(String str, boolean z) {
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = map;
        }
    }

    public String toString() {
        return o23.c0(gwf.S(0, this.c), ", ", me4.l(new StringBuilder(), this.a, '('), ")", new e98(21, this), 24);
    }
}
