package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.AssetManager;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.fresco.ui.common.ImagePerfDataListener;
import com.facebook.fresco.ui.common.c;
import com.facebook.fresco.ui.common.d;
import com.google.android.material.tabs.TabLayout;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class ur3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public ur3(xp0 xp0Var, r57 r57Var, yuf yufVar, ur3[] ur3VarArr) {
        this.b = xp0Var;
        this.c = r57Var;
        this.d = yufVar;
        this.e = ur3VarArr;
        this.f = r57Var.a;
        int iOrdinal = yufVar.ordinal();
        if (ur3VarArr != null) {
            ur3 ur3Var = ur3VarArr[iOrdinal];
            if (ur3Var == null && ur3Var == this) {
                return;
            }
            ur3VarArr[iOrdinal] = this;
        }
    }

    public void a() {
        if (this.a) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        ViewPager2 viewPager2 = (ViewPager2) this.c;
        f6c adapter = viewPager2.getAdapter();
        this.e = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.a = true;
        TabLayout tabLayout = (TabLayout) this.b;
        ic6 ic6Var = new ic6(tabLayout, 2);
        this.f = ic6Var;
        viewPager2.b(ic6Var);
        jt5 jt5Var = new jt5(3, viewPager2);
        this.g = jt5Var;
        tabLayout.a(jt5Var);
        jw4 jw4Var = new jw4(8, this);
        this.h = jw4Var;
        ((f6c) this.e).z(jw4Var);
        s();
        tabLayout.q(viewPager2.getCurrentItem(), 0.0f, true, true, true);
    }

    public ur3 b(syc sycVar) {
        ur3 ur3Var;
        r57 r57Var = (r57) this.c;
        yuf yufVarI = a06.I(r57Var, sycVar);
        char c = yufVarI.a;
        xp0 xp0Var = (xp0) this.b;
        xp0Var.u(c);
        xp0Var.j();
        String str = (String) this.g;
        if (str != null) {
            String strA = (String) this.h;
            if (strA == null) {
                strA = sycVar.a();
            }
            xp0Var.o();
            m(str);
            xp0Var.u(':');
            xp0Var.y();
            m(strA);
            this.g = null;
            this.h = null;
        }
        if (((yuf) this.d) == yufVarI) {
            return this;
        }
        ur3[] ur3VarArr = (ur3[]) this.e;
        return (ur3VarArr == null || (ur3Var = ur3VarArr[yufVarI.ordinal()]) == null) ? new ur3(xp0Var, r57Var, yufVarI, ur3VarArr) : ur3Var;
    }

    public void c() {
        f6c f6cVar = (f6c) this.e;
        if (f6cVar != null) {
            f6cVar.B((jw4) this.h);
            this.h = null;
        }
        ((TabLayout) this.b).l((jt5) this.g);
        ((ViewPager2) this.c).g((ic6) this.f);
        this.g = null;
        this.f = null;
        this.e = null;
        this.a = false;
    }

    public void d(boolean z) {
        if (this.a) {
            m(String.valueOf(z));
        } else {
            ((og0) ((xp0) this.b).b).K(String.valueOf(z));
        }
    }

    public void e(syc sycVar, int i, boolean z) {
        f(sycVar, i);
        d(z);
    }

    public void f(syc sycVar, int i) {
        int iOrdinal = ((yuf) this.d).ordinal();
        boolean z = true;
        xp0 xp0Var = (xp0) this.b;
        if (iOrdinal == 1) {
            if (!xp0Var.a) {
                xp0Var.u(',');
            }
            xp0Var.o();
            return;
        }
        if (iOrdinal == 2) {
            if (xp0Var.a) {
                this.a = true;
                xp0Var.o();
                return;
            }
            if (i % 2 == 0) {
                xp0Var.u(',');
                xp0Var.o();
            } else {
                xp0Var.u(':');
                xp0Var.y();
                z = false;
            }
            this.a = z;
            return;
        }
        if (iOrdinal != 3) {
            if (!xp0Var.a) {
                xp0Var.u(',');
            }
            xp0Var.o();
            bm3.x((r57) this.c, sycVar);
            m(sycVar.g(i));
            xp0Var.u(':');
            xp0Var.y();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            xp0Var.u(',');
            xp0Var.y();
            this.a = false;
        }
    }

    public void g(syc sycVar, int i) {
        m(sycVar.g(i));
    }

    public void h() {
        ((xp0) this.b).v("null");
    }

    public void i(syc sycVar, int i, Object obj) {
        d0e d0eVar = d0e.a;
        if (obj != null || ((t57) this.f).f) {
            j(sycVar, i, obj);
        }
    }

    public void j(syc sycVar, int i, Object obj) {
        d0e d0eVar = d0e.a;
        f(sycVar, i);
        d0e d0eVar2 = d0e.a;
        if (obj == null) {
            h();
        } else {
            l(d0eVar, obj);
        }
    }

    public void k(syc sycVar, int i, l77 l77Var, Object obj) {
        f(sycVar, i);
        l(l77Var, obj);
    }

    public void l(l77 l77Var, Object obj) {
        String strDiscriminator;
        r57 r57Var = (r57) this.c;
        t57 t57Var = r57Var.a;
        if (t57Var.i) {
            l77Var.b(this, obj);
            return;
        }
        int iT = hr1.t(t57Var.p);
        if (iT == 0) {
            strDiscriminator = null;
        } else {
            if (iT == 1) {
                d8 d8VarE = l77Var.d().e();
                if (hhd.f(d8VarE, t0e.f) || hhd.f(d8VarE, t0e.i)) {
                    Iterator it = l77Var.d().getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            strDiscriminator = r57Var.a.j;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof s57) {
                            strDiscriminator = ((s57) annotation).discriminator();
                            break;
                        }
                    }
                }
            } else if (iT != 2) {
                throw new NoWhenBranchMatchedException();
            }
            strDiscriminator = null;
        }
        if (strDiscriminator != null) {
            String strA = l77Var.d().a();
            this.g = strDiscriminator;
            this.h = strA;
        }
        l77Var.b(this, obj);
    }

    public void m(String str) {
        ((xp0) this.b).w(str);
    }

    public void n(syc sycVar, int i, String str) {
        f(sycVar, i);
        m(str);
    }

    public void o() {
        yuf yufVar = (yuf) this.d;
        char c = yufVar.b;
        xp0 xp0Var = (xp0) this.b;
        xp0Var.z();
        xp0Var.q();
        xp0Var.u(yufVar.b);
    }

    public void p(d dVar, sq6 sq6Var) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        y66 y66Var;
        lfc lfcVar;
        dVar.getClass();
        if (!this.a || (copyOnWriteArrayList = (CopyOnWriteArrayList) this.h) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        if (sq6Var == sq6.c && (y66Var = ((xwa) this.b).h) != null && (lfcVar = y66Var.d) != null) {
            Rect bounds = lfcVar.getBounds();
            bounds.width();
            d dVar2 = (d) this.d;
            dVar2.getClass();
            bounds.height();
            dVar2.getClass();
        }
        c cVarB2 = dVar.b2();
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        while (it.hasNext()) {
            ((ImagePerfDataListener) it.next()).onImageLoadStatusUpdated(cVarB2, sq6Var);
        }
    }

    public void q() {
        wr3 wr3Var = (wr3) this.d;
        rr3 rr3Var = (rr3) this.b;
        if (rr3Var != null) {
            rr3Var.changeEnded(wr3Var, (xr3) this.e);
        }
        rr3 rr3Var2 = (rr3) this.c;
        if (rr3Var2 != null) {
            wr3.c.remove(rr3Var2.getInstanceId());
            rr3Var2.changeEnded(wr3Var, (xr3) this.f);
        }
        Iterator it = ((List) this.g).iterator();
        while (it.hasNext()) {
            ((vr3) it.next()).b(rr3Var2, rr3Var, this.a);
        }
        if (wr3Var.a) {
            View view = (View) this.h;
            ViewParent parent = view != null ? view.getParent() : null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
        if (!wr3Var.d() || rr3Var == null) {
            return;
        }
        rr3Var.setNeedsAttach(false);
    }

    public FileInputStream r(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                ((tab) this.c).getClass();
            }
            return null;
        }
    }

    public void s() {
        TabLayout tabLayout = (TabLayout) this.b;
        tabLayout.k();
        f6c f6cVar = (f6c) this.e;
        if (f6cVar != null) {
            int iJ = f6cVar.j();
            for (int i = 0; i < iJ; i++) {
                j9e j9eVarI = tabLayout.i();
                ((m9e) this.d).c(j9eVarI, i);
                tabLayout.b(j9eVarI, tabLayout.b.size(), false);
            }
            if (iJ > 0) {
                int iMin = Math.min(((ViewPager2) this.c).getCurrentItem(), tabLayout.getTabCount() - 1);
                if (iMin != tabLayout.getSelectedTabPosition()) {
                    tabLayout.o(tabLayout.h(iMin), true);
                }
            }
        }
    }

    public void t(int i, Serializable serializable) {
        ((Executor) this.b).execute(new wg1(this, i, serializable, 6));
    }

    public void u() {
        ArrayList arrayList;
        y7c y7cVar;
        int i;
        if (this.a) {
            ArrayList<ServiceInfo> arrayList2 = new ArrayList();
            int i2 = Build.VERSION.SDK_INT;
            PackageManager packageManager = (PackageManager) this.e;
            if (i2 >= 30) {
                Intent intent = new Intent("android.media.MediaRoute2ProviderService");
                ArrayList arrayList3 = new ArrayList();
                Iterator<ResolveInfo> it = packageManager.queryIntentServices(intent, 0).iterator();
                while (it.hasNext()) {
                    arrayList3.add(it.next().serviceInfo);
                }
                arrayList2 = arrayList3;
            }
            Iterator<ResolveInfo> it2 = packageManager.queryIntentServices(new Intent("android.media.MediaRouteProviderService"), 0).iterator();
            int i3 = 0;
            while (true) {
                boolean zHasNext = it2.hasNext();
                arrayList = (ArrayList) this.f;
                boolean z = true;
                y7cVar = (y7c) this.c;
                if (!zHasNext) {
                    break;
                }
                ServiceInfo serviceInfo = it2.next().serviceInfo;
                if (serviceInfo != null) {
                    if ((yb8.d == null ? false : yb8.c().d) && !arrayList2.isEmpty()) {
                        for (ServiceInfo serviceInfo2 : arrayList2) {
                            if (!serviceInfo.packageName.equals(serviceInfo2.packageName) || !serviceInfo.name.equals(serviceInfo2.name)) {
                            }
                        }
                    }
                    String str = serviceInfo.packageName;
                    String str2 = serviceInfo.name;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            i4 = -1;
                            break;
                        }
                        ComponentName componentName = ((x7c) arrayList.get(i4)).x0;
                        if (componentName.getPackageName().equals(str) && componentName.getClassName().equals(str2)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i4 < 0) {
                        x7c x7cVar = new x7c((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        x7cVar.E0 = new ss8(this, x7cVar);
                        if (!x7cVar.A0) {
                            if (x7c.F0) {
                                x7cVar.toString();
                            }
                            x7cVar.A0 = true;
                            x7cVar.m();
                        }
                        i = i3 + 1;
                        arrayList.add(i3, x7cVar);
                        ((ub8) y7cVar).a(x7cVar);
                    } else if (i4 >= i3) {
                        x7c x7cVar2 = (x7c) arrayList.get(i4);
                        if (!x7cVar2.A0) {
                            if (x7c.F0) {
                                x7cVar2.toString();
                            }
                            x7cVar2.A0 = true;
                            x7cVar2.m();
                        }
                        if (x7cVar2.C0 == null) {
                            if (!x7cVar2.A0 || (x7cVar2.X == null && x7cVar2.z0.isEmpty())) {
                                z = false;
                            }
                            if (z) {
                                x7cVar2.l();
                                x7cVar2.i();
                            }
                        }
                        i = i3 + 1;
                        Collections.swap(arrayList, i4, i3);
                    }
                    i3 = i;
                }
            }
            if (i3 < arrayList.size()) {
                for (int size2 = arrayList.size() - 1; size2 >= i3; size2--) {
                    x7c x7cVar3 = (x7c) arrayList.get(size2);
                    ub8 ub8Var = (ub8) y7cVar;
                    wb8 wb8VarD = ub8Var.d(x7cVar3);
                    if (wb8VarD != null) {
                        x7cVar3.getClass();
                        yb8.b();
                        x7cVar3.o = null;
                        x7cVar3.h(null);
                        ub8Var.l(wb8VarD, null);
                        if (yb8.c) {
                            wb8VarD.toString();
                        }
                        ub8Var.m.b(514, wb8VarD);
                        ub8Var.i.remove(wb8VarD);
                    }
                    arrayList.remove(x7cVar3);
                    x7cVar3.E0 = null;
                    if (x7cVar3.A0) {
                        if (x7c.F0) {
                            x7cVar3.toString();
                        }
                        x7cVar3.A0 = false;
                        x7cVar3.m();
                    }
                }
            }
        }
    }

    public void v(boolean z) {
        this.a = z;
        if (!z) {
            dr6 dr6Var = (dr6) this.f;
            if (dr6Var != null) {
                ((xwa) this.b).g.removeListener(dr6Var);
            }
            xw5 xw5Var = (xw5) this.g;
            if (xw5Var != null) {
                xwa xwaVar = (xwa) this.b;
                synchronized (xwaVar) {
                    HashSet hashSet = xwaVar.G;
                    if (hashSet == null) {
                        return;
                    }
                    hashSet.remove(xw5Var);
                    return;
                }
            }
            return;
        }
        dr6 dr6Var2 = (dr6) this.f;
        d dVar = (d) this.d;
        b69 b69Var = (b69) this.c;
        if (dr6Var2 == null) {
            this.f = new dr6(b69Var, dVar, this);
        }
        if (((cr6) this.e) == null) {
            this.e = new cr6(b69Var, dVar);
        }
        if (((xw5) this.g) == null) {
            this.g = new xw5((cr6) this.e);
        }
        dr6 dr6Var3 = (dr6) this.f;
        if (dr6Var3 != null) {
            ((xwa) this.b).g.addListener(dr6Var3);
        }
        xw5 xw5Var2 = (xw5) this.g;
        if (xw5Var2 != null) {
            xwa xwaVar2 = (xwa) this.b;
            synchronized (xwaVar2) {
                try {
                    if (xwaVar2.G == null) {
                        xwaVar2.G = new HashSet();
                    }
                    xwaVar2.G.add(xw5Var2);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean w() {
        return ((t57) this.f).a;
    }

    public ur3(AwakeTimeSinceBootClock awakeTimeSinceBootClock, xwa xwaVar) {
        this.c = awakeTimeSinceBootClock;
        this.b = xwaVar;
        d dVar = new d(6);
        sq6 sq6Var = sq6.a;
        mdf mdfVar = mdf.a;
        this.d = dVar;
    }

    public ur3(Context context, y7c y7cVar) {
        this.f = new ArrayList();
        this.g = new an(10, this);
        this.h = new vp6(23, this);
        this.b = context;
        this.c = y7cVar;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }

    public ur3(TabLayout tabLayout, ViewPager2 viewPager2, m9e m9eVar) {
        this.b = tabLayout;
        this.c = viewPager2;
        this.d = m9eVar;
    }

    public ur3(AssetManager assetManager, Executor executor, tab tabVar, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = tabVar;
        this.f = str;
        this.e = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i <= 34) {
            switch (i) {
                case 29:
                case 30:
                    bArr = r1g.e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = r1g.d;
                    break;
            }
        }
        this.d = bArr;
    }

    public ur3(rr3 rr3Var, wr3 wr3Var, xr3 xr3Var, rr3 rr3Var2, List list, View view, xr3 xr3Var2, boolean z, ViewGroup viewGroup) {
        this.b = rr3Var;
        this.d = wr3Var;
        this.e = xr3Var;
        this.c = rr3Var2;
        this.g = list;
        this.h = view;
        this.f = xr3Var2;
        this.a = z;
    }
}
