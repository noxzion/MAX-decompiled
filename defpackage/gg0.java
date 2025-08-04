package defpackage;

/* loaded from: classes2.dex */
public final class gg0 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final sb9 d;
    public final sb9 e;
    public final sb9 f;

    public gg0(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        int i = bz6.a;
        this.d = new sb9(6);
        this.e = new sb9(6);
        this.f = new sb9(6);
    }

    public final void a(int i, int i2, int i3) {
        Integer numD = ((xg9) this.c.getValue()).d();
        if (numD != null) {
            b("clicked", ((i03) ((f03) this.a.getValue())).D(), i, numD.intValue(), i2, i3);
        }
    }

    public final void b(String str, long j, int i, int i2, int i3, int i4) {
        String str2;
        String str3;
        String str4;
        bd bdVar = (bd) this.b.getValue();
        ht7 ht7Var = new ht7();
        if (i == 1) {
            str2 = "push";
        } else if (i == 2) {
            str2 = "contacts";
        } else {
            if (i != 3) {
                throw null;
            }
            str2 = "mic";
        }
        ht7Var.put("bannerType", str2);
        ht7Var.put("screen", Integer.valueOf(i2));
        if (i3 == 1) {
            str3 = "small";
        } else if (i3 == 2) {
            str3 = "medium";
        } else {
            if (i3 != 3) {
                throw null;
            }
            str3 = "large";
        }
        ht7Var.put("bannerSize", str3);
        if (i4 == 1) {
            str4 = "carousel";
        } else {
            if (i4 != 2) {
                throw null;
            }
            str4 = "banner";
        }
        ht7Var.put("bannerShowType", str4);
        ht7 ht7VarB = ht7Var.b();
        a07 a07Var = new a07();
        a07Var.c = "BANNER";
        a07Var.b = ((lqc) ((f03) this.a.getValue())).s();
        a07Var.X = j;
        a07Var.o = str;
        a07Var.a = System.currentTimeMillis();
        a07Var.c(ht7VarB);
        bdVar.j(a07Var.d());
    }
}
