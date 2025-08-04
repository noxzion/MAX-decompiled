package defpackage;

import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes.dex */
public final class jc6 {
    public final ViewPager2 a;
    public final nc6 b;
    public boolean c;
    public f6c d;
    public ic6 e;
    public jw4 f;

    public jc6(ViewPager2 viewPager2, nc6 nc6Var) {
        this.a = viewPager2;
        this.b = nc6Var;
    }

    public final void a() {
        f6c f6cVar = this.d;
        if (f6cVar == null) {
            return;
        }
        try {
            int iJ = f6cVar.j();
            this.b.b(iJ, iJ == 0 ? 0 : Math.min(this.a.getCurrentItem(), iJ - 1));
        } catch (IllegalArgumentException e) {
            udd.S(jc6.class.getName(), "updatePagesNumber error: " + e.getMessage(), e);
        }
    }
}
