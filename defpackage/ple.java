package defpackage;

import android.os.Parcel;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class ple implements nl8, n8c {
    public final Object a;

    public /* synthetic */ ple(Object obj) {
        this.a = obj;
    }

    public void a(String str) {
        eef eefVar = ((def) this.a).b;
        eefVar.getClass();
        eefVar.q.n("handleWebSocketClosed, reason=" + str);
        eefVar.d();
    }

    @Override // defpackage.n8c
    public void accept(Object obj, Object obj2) {
        vde vdeVar = (vde) obj2;
        v2g v2gVar = (v2g) obj;
        pm7 pm7Var = (pm7) this.a;
        a24.h("locationSettingsRequest can't be null", pm7Var != null);
        g6g g6gVar = (g6g) v2gVar.o();
        r2g r2gVar = new r2g(0, vdeVar);
        Parcel parcelG0 = g6gVar.G0();
        t1g.b(parcelG0, pm7Var);
        parcelG0.writeStrongBinder(r2gVar);
        parcelG0.writeString(null);
        g6gVar.H0(parcelG0, 63);
    }

    public void b() {
        eef eefVar = ((def) this.a).b;
        eefVar.q.n("handleWebSocketOpen");
        eefVar.n.onConnected();
        lv1 lv1Var = eefVar.m;
        if (lv1Var != null) {
            synchronized (((mfd) lv1Var.b).f) {
                try {
                    mfd mfdVar = (mfd) lv1Var.b;
                    if (mfdVar.q) {
                        mfdVar.t = mfdVar.s;
                    }
                } finally {
                }
            }
        }
    }

    @Override // defpackage.nl8
    public boolean d(pl8 pl8Var, MenuItem menuItem) {
        nl8 nl8Var = ((Toolbar) this.a).g1;
        return nl8Var != null && nl8Var.d(pl8Var, menuItem);
    }

    @Override // defpackage.nl8
    public void r(pl8 pl8Var) {
        Toolbar toolbar = (Toolbar) this.a;
        i7 i7Var = toolbar.a.w0;
        if (i7Var == null || !i7Var.j()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.Y0.b).iterator();
            while (it.hasNext()) {
                ((mx5) it.next()).a.t(pl8Var);
            }
        }
        nl8 nl8Var = toolbar.g1;
        if (nl8Var != null) {
            nl8Var.r(pl8Var);
        }
    }
}
