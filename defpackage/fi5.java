package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.a;
import androidx.fragment.app.c;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes2.dex */
public abstract class fi5 extends tia {
    public final c c;
    public hd0 d = null;
    public final kr7 e = new kr7(10);
    public final boolean f;
    public final HashMap g;
    public a h;

    public fi5(vx5 vx5Var) {
        new lhd(19, (byte) 0);
        this.g = new HashMap();
        this.h = null;
        this.c = vx5Var;
        this.f = false;
    }

    @Override // defpackage.tia
    public void a(ViewGroup viewGroup, int i, a aVar) {
        String str;
        hd0 hd0Var = this.d;
        c cVar = this.c;
        if (hd0Var == null) {
            cVar.getClass();
            this.d = new hd0(cVar);
        }
        HashMap map = this.g;
        Iterator it = map.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            } else {
                str = (String) it.next();
                if (aVar.equals((a) map.get(str))) {
                    break;
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            boolean zP0 = aVar.p0();
            kr7 kr7Var = this.e;
            if (zP0) {
                kr7Var.d(str, new ei5(str, cVar.b0(aVar)));
            } else {
                kr7Var.e(str);
            }
            map.remove(str);
        }
        this.d.h(aVar);
    }

    @Override // defpackage.tia
    public final void e(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.g.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    ei5 ei5Var = (ei5) parcelable2;
                    this.e.d(ei5Var.a, ei5Var);
                }
            }
            i(bundle);
        }
    }

    @Override // defpackage.tia
    public final void f(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    public abstract a g(int i);

    public abstract String h(int i);

    public void i(Bundle bundle) {
        for (String str : bundle.keySet()) {
            if (str.startsWith("f")) {
                try {
                    a aVarH = this.c.H(str, bundle);
                    if (aVarH != null) {
                        aVarH.a1(false);
                        this.g.put(str.substring(1), aVarH);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }
}
