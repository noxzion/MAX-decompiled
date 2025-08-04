package defpackage;

/* loaded from: classes2.dex */
public final class v70 {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public v70(t97 t97Var, t97 t97Var2, sma smaVar) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = ez3.O(3, new x2(smaVar, 3, this));
    }

    public final boolean a() {
        t97 t97Var = this.a;
        boolean zG = ((ed3) t97Var.getValue()).g();
        boolean z = ((ed3) t97Var.getValue()).b() == wd3.c;
        t97 t97Var2 = this.b;
        int i = ((j2b) ((g2b) t97Var2.getValue())).c.g.getInt("app.video.auto.play", 1);
        if (i != 0) {
            if (i == 1) {
                return z;
            }
        } else if (z || ((j2b) ((g2b) t97Var2.getValue())).c.m() || !zG) {
            return true;
        }
        return false;
    }
}
