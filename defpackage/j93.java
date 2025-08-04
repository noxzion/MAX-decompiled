package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class j93 {
    public ws6 a;
    public lk9 b;
    public qs4 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public boolean h;

    public j93(List list, lk9 lk9Var, qs4 qs4Var, boolean z, boolean z2, boolean z3, int i, boolean z4) {
        oyb.c("Audio transmuxing and audio track forcing are not allowed together.", (z2 && z) ? false : true);
        this.a = ws6.j(list);
        this.b = lk9Var;
        this.c = qs4Var;
        this.e = z2;
        this.f = z3;
        this.d = z;
        this.g = i;
        this.h = z4;
    }

    public j93 a() {
        ws6 ws6Var = this.a;
        boolean z = this.f;
        int i = this.g;
        return new j93(ws6Var, this.b, this.c, this.d, this.e, z, i, this.h && i == 0);
    }

    public j93 b() {
        j93 j93Var = new j93();
        j93Var.a = this.a;
        j93Var.b = this.b;
        j93Var.c = this.c;
        j93Var.d = this.d;
        j93Var.e = this.e;
        j93Var.f = this.f;
        j93Var.g = this.g;
        j93Var.h = this.h;
        return j93Var;
    }

    public void c(List list) {
        oyb.c("The composition must contain at least one EditedMediaItemSequence.", !list.isEmpty());
        this.a = ws6.j(list);
    }
}
