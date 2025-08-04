package defpackage;

import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class tb6 extends n1g {
    public final /* synthetic */ n1g f;
    public final /* synthetic */ n1g g;

    public tb6(n1g n1gVar, n1g n1gVar2) {
        super(10);
        this.f = n1gVar;
        this.g = n1gVar2;
    }

    @Override // defpackage.n1g
    public final int m(View view, int i, int i2) {
        WeakHashMap weakHashMap = eaf.a;
        return (view.getLayoutDirection() == 1 ? this.g : this.f).m(view, i, i2);
    }

    @Override // defpackage.n1g
    public final String p() {
        return "SWITCHING[L:" + this.f.p() + ", R:" + this.g.p() + "]";
    }

    @Override // defpackage.n1g
    public final int r(View view, int i) {
        WeakHashMap weakHashMap = eaf.a;
        return (view.getLayoutDirection() == 1 ? this.g : this.f).r(view, i);
    }
}
