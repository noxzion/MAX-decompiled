package defpackage;

import android.view.View;
import java.util.List;

/* loaded from: classes.dex */
public final class dd7 {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final void a(View view) {
        int i;
        int size = this.k.size();
        View view2 = null;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            View view3 = ((b7c) this.k.get(i3)).a;
            n6c n6cVar = (n6c) view3.getLayoutParams();
            if (view3 != view && !n6cVar.a.p() && (i = (n6cVar.a.i() - this.d) * this.e) >= 0 && i < i2) {
                view2 = view3;
                if (i == 0) {
                    break;
                } else {
                    i2 = i;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((n6c) view2.getLayoutParams()).a.i();
        }
    }

    public final View b(t6c t6cVar) {
        List list = this.k;
        if (list == null) {
            View view = t6cVar.j(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((b7c) this.k.get(i)).a;
            n6c n6cVar = (n6c) view2.getLayoutParams();
            if (!n6cVar.a.p() && this.d == n6cVar.a.i()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
