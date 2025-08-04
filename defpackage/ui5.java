package defpackage;

import android.util.SparseBooleanArray;

/* loaded from: classes.dex */
public final class ui5 {
    public final /* synthetic */ int a;
    public final SparseBooleanArray b;
    public boolean c;

    public ui5(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new SparseBooleanArray();
                break;
            default:
                this.b = new SparseBooleanArray();
                break;
        }
    }

    public final void a(int i) {
        switch (this.a) {
            case 0:
                swb.h(!this.c);
                this.b.append(i, true);
                break;
            default:
                oyb.k(!this.c);
                this.b.append(i, true);
                break;
        }
    }

    public void b(wi5 wi5Var) {
        for (int i = 0; i < wi5Var.a.size(); i++) {
            a(wi5Var.b(i));
        }
    }

    public void c(int... iArr) {
        for (int i : iArr) {
            a(i);
        }
    }

    public vi5 d() {
        swb.h(!this.c);
        this.c = true;
        return new vi5(this.b);
    }

    public wi5 e() {
        oyb.k(!this.c);
        this.c = true;
        return new wi5(this.b);
    }
}
