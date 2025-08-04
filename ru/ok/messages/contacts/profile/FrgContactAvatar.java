package ru.ok.messages.contacts.profile;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import defpackage.a06;
import defpackage.a1e;
import defpackage.bk4;
import defpackage.bsb;
import defpackage.cg3;
import defpackage.cic;
import defpackage.dk4;
import defpackage.ek8;
import defpackage.er6;
import defpackage.fr6;
import defpackage.gqd;
import defpackage.gy9;
import defpackage.j2b;
import defpackage.j6;
import defpackage.jlc;
import defpackage.js;
import defpackage.k93;
import defpackage.mif;
import defpackage.nbe;
import defpackage.nv6;
import defpackage.o2a;
import defpackage.pv0;
import defpackage.r5;
import defpackage.swb;
import defpackage.tic;
import defpackage.tr6;
import defpackage.tz;
import defpackage.u10;
import defpackage.wx3;
import defpackage.xq6;
import defpackage.xz;
import defpackage.y06;
import defpackage.y5;
import defpackage.yle;
import defpackage.yqb;
import defpackage.ywa;
import defpackage.z06;
import defpackage.z66;
import defpackage.zhc;
import defpackage.zrb;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import one.me.sdk.zoom.ZoomableDraweeView;
import ru.ok.messages.contacts.profile.ActContactAvatars;
import ru.ok.messages.contacts.profile.FrgContactAvatarsLoader;
import ru.ok.messages.views.dialogs.SaveToGalleryDialog;
import ru.ok.messages.views.fragments.FrgSlideOut;
import ru.ok.messages.views.widgets.SlideOutLayout;

/* loaded from: classes2.dex */
public class FrgContactAvatar extends FrgSlideOut {
    public ArrayList G1;
    public Long H1;
    public boolean I1;
    public boolean J1;
    public long K1;
    public long L1;
    public boolean M1;

    @Override // androidx.fragment.app.a
    public final boolean H0(MenuItem menuItem) {
        z06 z06Var;
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            if (h1() == null) {
                return true;
            }
            c0().finish();
            return true;
        }
        if (itemId == yqb.menu_avatar_photo__save_to_gallery) {
            if (h1() == null || !this.s1) {
                return true;
            }
            SaveToGalleryDialog.o1((String) ek8.u(this.G1), false).l1(this.J0, "ru.ok.messages.views.dialogs.SaveToGalleryDialog");
            return true;
        }
        if (itemId == yqb.menu_avatar_photo__share) {
            long jN = ((j2b) ((gy9) this.u1.c()).z()).a.n();
            this.K1 = jN;
            ((xq6) ((o2a) ((k93) this.t1.b)).getAccessor().c(xq6.class)).a((String) ek8.u(this.G1), new y06(jN, (String) ek8.u(this.G1), new WeakReference(this), 0));
            return true;
        }
        if (itemId == yqb.menu_avatar_photo__make_main) {
            LayoutInflater.Factory factoryH1 = h1();
            z06Var = factoryH1 instanceof z06 ? (z06) factoryH1 : null;
            if (z06Var == null) {
                return true;
            }
            final long jLongValue = this.H1.longValue();
            String str = (String) ek8.u(this.G1);
            final ActContactAvatars actContactAvatars = (ActContactAvatars) z06Var;
            tic.b(actContactAvatars.k1);
            final int i = 2;
            actContactAvatars.k1 = tic.a(new y5(actContactAvatars, str, jLongValue), ((nbe) ((o2a) ((k93) actContactAvatars.O0.b)).q()).a(), new j6() { // from class: x5
                @Override // defpackage.j6
                public final void run() throws Resources.NotFoundException {
                    long j = jLongValue;
                    int i2 = 0;
                    ActContactAvatars actContactAvatars2 = actContactAvatars;
                    switch (i) {
                        case 0:
                            int i3 = ActContactAvatars.l1;
                            ((di3) ((o2a) ((k93) actContactAvatars2.O0.b)).getAccessor().c(di3.class)).d(0L, null, null);
                            gy9 gy9Var = (gy9) ((pk) ((o2a) ((k93) actContactAvatars2.O0.b)).getAccessor().c(pk.class));
                            long jD = sce.d(gy9Var.A(), new a9c(((j2b) gy9Var.z()).a.n(), j), false, 0, 12);
                            if (actContactAvatars2.c1 == null) {
                                actContactAvatars2.c1 = new zt3();
                            }
                            actContactAvatars2.c1.add(Long.valueOf(jD));
                            break;
                        case 1:
                            int i4 = ActContactAvatars.l1;
                            actContactAvatars2.getClass();
                            int i5 = cic.p2;
                            Handler handler = a06.h;
                            a06.H(0, actContactAvatars2, actContactAvatars2.getString(i5));
                            int currentItem = actContactAvatars2.Z0.getCurrentItem();
                            FrgContactAvatarsLoader frgContactAvatarsLoader = actContactAvatars2.b1;
                            Iterator it = frgContactAvatarsLoader.H1.iterator();
                            int i6 = 0;
                            while (it.hasNext()) {
                                if (((Long) ((AbstractMap.SimpleEntry) it.next()).getValue()).equals(Long.valueOf(j))) {
                                    it.remove();
                                    int i7 = frgContactAvatarsLoader.K1 - 1;
                                    if (i6 == i7) {
                                        frgContactAvatarsLoader.K1 = i7;
                                        if (i7 <= 0) {
                                            i7 = 0;
                                        }
                                        frgContactAvatarsLoader.K1 = i7;
                                    } else {
                                        int i8 = frgContactAvatarsLoader.J1 - 1;
                                        frgContactAvatarsLoader.J1 = i8;
                                        if (i8 <= 0) {
                                            i8 = 0;
                                        }
                                        frgContactAvatarsLoader.J1 = i8;
                                    }
                                }
                                i6++;
                            }
                            if (!actContactAvatars2.b1.H1.isEmpty()) {
                                int i9 = currentItem - 1;
                                if (currentItem > 0 && actContactAvatars2.g1 == currentItem) {
                                    actContactAvatars2.g1 = i9;
                                    actContactAvatars2.a1.k = i9;
                                }
                                FrgContactAvatarsLoader frgContactAvatarsLoader2 = actContactAvatars2.b1;
                                actContactAvatars2.j0(frgContactAvatarsLoader2.J1 + frgContactAvatarsLoader2.K1, frgContactAvatarsLoader2.H1);
                                if (currentItem > 0) {
                                    ViewPager viewPager = actContactAvatars2.Z0;
                                    viewPager.N0 = false;
                                    viewPager.v(i9, 0, false, false);
                                    break;
                                }
                            } else {
                                actContactAvatars2.finish();
                                break;
                            }
                            break;
                        default:
                            int i10 = ActContactAvatars.l1;
                            actContactAvatars2.getClass();
                            int i11 = cic.h2;
                            Handler handler2 = a06.h;
                            a06.H(0, actContactAvatars2, actContactAvatars2.getString(i11));
                            long j2 = jLongValue;
                            if (j2 != 0) {
                                if (actContactAvatars2.d1 == null) {
                                    actContactAvatars2.d1 = new ArrayList();
                                }
                                actContactAvatars2.d1.add(Long.valueOf(((gy9) ((pk) ((o2a) ((k93) actContactAvatars2.O0.b)).getAccessor().c(pk.class))).I(2, j2, null, null, null, null, null, null)));
                            }
                            while (true) {
                                ArrayList arrayList = actContactAvatars2.e1;
                                if (i2 >= arrayList.size()) {
                                    break;
                                } else if (((Long) ((AbstractMap.SimpleEntry) arrayList.get(i2)).getValue()).equals(Long.valueOf(j2))) {
                                    actContactAvatars2.g1 = i2;
                                    actContactAvatars2.a1.k = i2;
                                    FrgContactAvatarsLoader frgContactAvatarsLoader3 = actContactAvatars2.b1;
                                    actContactAvatars2.j0(frgContactAvatarsLoader3.J1 + frgContactAvatarsLoader3.K1, frgContactAvatarsLoader3.H1);
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                    }
                }
            }, new pv0(13), ((nbe) ((o2a) ((k93) actContactAvatars.O0.b)).q()).b());
            return true;
        }
        if (itemId != yqb.menu_avatar_photo__delete) {
            return true;
        }
        LayoutInflater.Factory factoryH12 = h1();
        z06Var = factoryH12 instanceof z06 ? (z06) factoryH12 : null;
        if (z06Var == null) {
            return true;
        }
        final long jLongValue2 = this.H1.longValue();
        final ActContactAvatars actContactAvatars2 = (ActContactAvatars) z06Var;
        tic.b(actContactAvatars2.k1);
        final int i2 = 0;
        final int i3 = 1;
        actContactAvatars2.k1 = tic.a(new j6() { // from class: x5
            @Override // defpackage.j6
            public final void run() throws Resources.NotFoundException {
                long j = jLongValue2;
                int i22 = 0;
                ActContactAvatars actContactAvatars22 = actContactAvatars2;
                switch (i2) {
                    case 0:
                        int i32 = ActContactAvatars.l1;
                        ((di3) ((o2a) ((k93) actContactAvatars22.O0.b)).getAccessor().c(di3.class)).d(0L, null, null);
                        gy9 gy9Var = (gy9) ((pk) ((o2a) ((k93) actContactAvatars22.O0.b)).getAccessor().c(pk.class));
                        long jD = sce.d(gy9Var.A(), new a9c(((j2b) gy9Var.z()).a.n(), j), false, 0, 12);
                        if (actContactAvatars22.c1 == null) {
                            actContactAvatars22.c1 = new zt3();
                        }
                        actContactAvatars22.c1.add(Long.valueOf(jD));
                        break;
                    case 1:
                        int i4 = ActContactAvatars.l1;
                        actContactAvatars22.getClass();
                        int i5 = cic.p2;
                        Handler handler = a06.h;
                        a06.H(0, actContactAvatars22, actContactAvatars22.getString(i5));
                        int currentItem = actContactAvatars22.Z0.getCurrentItem();
                        FrgContactAvatarsLoader frgContactAvatarsLoader = actContactAvatars22.b1;
                        Iterator it = frgContactAvatarsLoader.H1.iterator();
                        int i6 = 0;
                        while (it.hasNext()) {
                            if (((Long) ((AbstractMap.SimpleEntry) it.next()).getValue()).equals(Long.valueOf(j))) {
                                it.remove();
                                int i7 = frgContactAvatarsLoader.K1 - 1;
                                if (i6 == i7) {
                                    frgContactAvatarsLoader.K1 = i7;
                                    if (i7 <= 0) {
                                        i7 = 0;
                                    }
                                    frgContactAvatarsLoader.K1 = i7;
                                } else {
                                    int i8 = frgContactAvatarsLoader.J1 - 1;
                                    frgContactAvatarsLoader.J1 = i8;
                                    if (i8 <= 0) {
                                        i8 = 0;
                                    }
                                    frgContactAvatarsLoader.J1 = i8;
                                }
                            }
                            i6++;
                        }
                        if (!actContactAvatars22.b1.H1.isEmpty()) {
                            int i9 = currentItem - 1;
                            if (currentItem > 0 && actContactAvatars22.g1 == currentItem) {
                                actContactAvatars22.g1 = i9;
                                actContactAvatars22.a1.k = i9;
                            }
                            FrgContactAvatarsLoader frgContactAvatarsLoader2 = actContactAvatars22.b1;
                            actContactAvatars22.j0(frgContactAvatarsLoader2.J1 + frgContactAvatarsLoader2.K1, frgContactAvatarsLoader2.H1);
                            if (currentItem > 0) {
                                ViewPager viewPager = actContactAvatars22.Z0;
                                viewPager.N0 = false;
                                viewPager.v(i9, 0, false, false);
                                break;
                            }
                        } else {
                            actContactAvatars22.finish();
                            break;
                        }
                        break;
                    default:
                        int i10 = ActContactAvatars.l1;
                        actContactAvatars22.getClass();
                        int i11 = cic.h2;
                        Handler handler2 = a06.h;
                        a06.H(0, actContactAvatars22, actContactAvatars22.getString(i11));
                        long j2 = jLongValue2;
                        if (j2 != 0) {
                            if (actContactAvatars22.d1 == null) {
                                actContactAvatars22.d1 = new ArrayList();
                            }
                            actContactAvatars22.d1.add(Long.valueOf(((gy9) ((pk) ((o2a) ((k93) actContactAvatars22.O0.b)).getAccessor().c(pk.class))).I(2, j2, null, null, null, null, null, null)));
                        }
                        while (true) {
                            ArrayList arrayList = actContactAvatars22.e1;
                            if (i22 >= arrayList.size()) {
                                break;
                            } else if (((Long) ((AbstractMap.SimpleEntry) arrayList.get(i22)).getValue()).equals(Long.valueOf(j2))) {
                                actContactAvatars22.g1 = i22;
                                actContactAvatars22.a1.k = i22;
                                FrgContactAvatarsLoader frgContactAvatarsLoader3 = actContactAvatars22.b1;
                                actContactAvatars22.j0(frgContactAvatarsLoader3.J1 + frgContactAvatarsLoader3.K1, frgContactAvatarsLoader3.H1);
                                break;
                            } else {
                                i22++;
                            }
                        }
                }
            }
        }, ((nbe) ((o2a) ((k93) actContactAvatars2.O0.b)).q()).a(), new j6() { // from class: x5
            @Override // defpackage.j6
            public final void run() throws Resources.NotFoundException {
                long j = jLongValue2;
                int i22 = 0;
                ActContactAvatars actContactAvatars22 = actContactAvatars2;
                switch (i3) {
                    case 0:
                        int i32 = ActContactAvatars.l1;
                        ((di3) ((o2a) ((k93) actContactAvatars22.O0.b)).getAccessor().c(di3.class)).d(0L, null, null);
                        gy9 gy9Var = (gy9) ((pk) ((o2a) ((k93) actContactAvatars22.O0.b)).getAccessor().c(pk.class));
                        long jD = sce.d(gy9Var.A(), new a9c(((j2b) gy9Var.z()).a.n(), j), false, 0, 12);
                        if (actContactAvatars22.c1 == null) {
                            actContactAvatars22.c1 = new zt3();
                        }
                        actContactAvatars22.c1.add(Long.valueOf(jD));
                        break;
                    case 1:
                        int i4 = ActContactAvatars.l1;
                        actContactAvatars22.getClass();
                        int i5 = cic.p2;
                        Handler handler = a06.h;
                        a06.H(0, actContactAvatars22, actContactAvatars22.getString(i5));
                        int currentItem = actContactAvatars22.Z0.getCurrentItem();
                        FrgContactAvatarsLoader frgContactAvatarsLoader = actContactAvatars22.b1;
                        Iterator it = frgContactAvatarsLoader.H1.iterator();
                        int i6 = 0;
                        while (it.hasNext()) {
                            if (((Long) ((AbstractMap.SimpleEntry) it.next()).getValue()).equals(Long.valueOf(j))) {
                                it.remove();
                                int i7 = frgContactAvatarsLoader.K1 - 1;
                                if (i6 == i7) {
                                    frgContactAvatarsLoader.K1 = i7;
                                    if (i7 <= 0) {
                                        i7 = 0;
                                    }
                                    frgContactAvatarsLoader.K1 = i7;
                                } else {
                                    int i8 = frgContactAvatarsLoader.J1 - 1;
                                    frgContactAvatarsLoader.J1 = i8;
                                    if (i8 <= 0) {
                                        i8 = 0;
                                    }
                                    frgContactAvatarsLoader.J1 = i8;
                                }
                            }
                            i6++;
                        }
                        if (!actContactAvatars22.b1.H1.isEmpty()) {
                            int i9 = currentItem - 1;
                            if (currentItem > 0 && actContactAvatars22.g1 == currentItem) {
                                actContactAvatars22.g1 = i9;
                                actContactAvatars22.a1.k = i9;
                            }
                            FrgContactAvatarsLoader frgContactAvatarsLoader2 = actContactAvatars22.b1;
                            actContactAvatars22.j0(frgContactAvatarsLoader2.J1 + frgContactAvatarsLoader2.K1, frgContactAvatarsLoader2.H1);
                            if (currentItem > 0) {
                                ViewPager viewPager = actContactAvatars22.Z0;
                                viewPager.N0 = false;
                                viewPager.v(i9, 0, false, false);
                                break;
                            }
                        } else {
                            actContactAvatars22.finish();
                            break;
                        }
                        break;
                    default:
                        int i10 = ActContactAvatars.l1;
                        actContactAvatars22.getClass();
                        int i11 = cic.h2;
                        Handler handler2 = a06.h;
                        a06.H(0, actContactAvatars22, actContactAvatars22.getString(i11));
                        long j2 = jLongValue2;
                        if (j2 != 0) {
                            if (actContactAvatars22.d1 == null) {
                                actContactAvatars22.d1 = new ArrayList();
                            }
                            actContactAvatars22.d1.add(Long.valueOf(((gy9) ((pk) ((o2a) ((k93) actContactAvatars22.O0.b)).getAccessor().c(pk.class))).I(2, j2, null, null, null, null, null, null)));
                        }
                        while (true) {
                            ArrayList arrayList = actContactAvatars22.e1;
                            if (i22 >= arrayList.size()) {
                                break;
                            } else if (((Long) ((AbstractMap.SimpleEntry) arrayList.get(i22)).getValue()).equals(Long.valueOf(j2))) {
                                actContactAvatars22.g1 = i22;
                                actContactAvatars22.a1.k = i22;
                                FrgContactAvatarsLoader frgContactAvatarsLoader3 = actContactAvatars22.b1;
                                actContactAvatars22.j0(frgContactAvatarsLoader3.J1 + frgContactAvatarsLoader3.K1, frgContactAvatarsLoader3.H1);
                                break;
                            } else {
                                i22++;
                            }
                        }
                }
            }
        }, new pv0(12), ((nbe) ((o2a) ((k93) actContactAvatars2.O0.b)).q()).b());
        return true;
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void M0(Bundle bundle) {
        super.M0(bundle);
        bundle.putLong("ru.ok.tamtam.extra.DOWNLOAD_REQ_ID", this.K1);
        bundle.putLong("ru.ok.tamtam.extra.EXTRA_DOWNLOAD_AS_BG_REQ_ID", this.L1);
        bundle.putBoolean("ru.ok.tamtam.extra.IMAGE_LOAD_FAILED", this.M1);
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final String g1() {
        return null;
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final void m1(int i, int i2, Intent intent) {
    }

    @Override // ru.ok.messages.views.fragments.FrgSlideOut, ru.ok.messages.views.fragments.base.FrgBase
    public final void n1(r5 r5Var) {
        super.n1(r5Var);
        if (!(r5Var instanceof z06)) {
            throw new RuntimeException("Activity used with FrgContactAvatar must implement FrgContactAvatar.Listener interface");
        }
    }

    @a1e
    public void onEvent(bk4 bk4Var) {
        long j = this.K1;
        long j2 = bk4Var.a;
        HashSet hashSet = this.w1;
        String str = bk4Var.c;
        if (j == j2) {
            if (!this.s1) {
                wx3.C(hashSet, bk4Var, true);
                return;
            } else {
                swb.N(c0(), new File(str), ((o2a) ((k93) this.t1.b)).h());
                k1();
                return;
            }
        }
        if (this.L1 != j2 || TextUtils.isEmpty(str)) {
            return;
        }
        if (!this.s1) {
            wx3.C(hashSet, bk4Var, true);
        } else {
            k1();
            new gqd(((o2a) ((k93) this.t1.b)).h(), ((o2a) ((k93) this.t1.b)).f(), ((o2a) ((k93) this.t1.b)).n().b).a(this, str);
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void w0(Bundle bundle) {
        super.w0(bundle);
        this.G1 = this.Z.getStringArrayList("ru.ok.tamtam.extra.AVATAR_URL");
        this.H1 = Long.valueOf(this.Z.getLong("ru.ok.tamtam.extra.AVATAR_ID"));
        this.I1 = this.Z.getBoolean("ru.ok.tamtam.extra.DELETE_OPTION");
        this.J1 = this.Z.getBoolean("ru.ok.tamtam.extra.MAKE_MAIN_OPTION");
        if (bundle != null) {
            this.K1 = bundle.getLong("ru.ok.tamtam.extra.DOWNLOAD_REQ_ID");
            this.L1 = bundle.getLong("ru.ok.tamtam.extra.EXTRA_DOWNLOAD_AS_BG_REQ_ID");
            this.M1 = bundle.getBoolean("ru.ok.tamtam.extra.IMAGE_LOAD_FAILED");
        }
    }

    @Override // androidx.fragment.app.a
    public final void x0(Menu menu, MenuInflater menuInflater) {
        ActContactAvatars actContactAvatars;
        int i;
        AbstractMap.SimpleEntry simpleEntry;
        long jLongValue = this.H1.longValue();
        LayoutInflater.Factory factoryH1 = h1();
        z06 z06Var = factoryH1 instanceof z06 ? (z06) factoryH1 : null;
        long jLongValue2 = -1;
        if (z06Var != null && (i = (actContactAvatars = (ActContactAvatars) z06Var).h1) >= 0) {
            ArrayList arrayList = actContactAvatars.e1;
            if (i < arrayList.size() && (simpleEntry = (AbstractMap.SimpleEntry) arrayList.get(actContactAvatars.h1)) != null && simpleEntry.getValue() != null) {
                jLongValue2 = ((Long) simpleEntry.getValue()).longValue();
            }
        }
        if (jLongValue == jLongValue2) {
            menu.clear();
            menuInflater.inflate(bsb.menu_avatar_photo, menu);
            LayoutInflater.Factory factoryC0 = c0();
            mif mifVarA = factoryC0 instanceof yle ? ((yle) factoryC0).a() : null;
            if (mifVarA == null) {
                return;
            }
            MenuItem menuItemG = mifVarA.g(yqb.menu_avatar_photo__make_main);
            boolean z = false;
            if (menuItemG != null) {
                menuItemG.setVisible(this.I1 && this.J1 && this.H1.longValue() != 0);
            }
            MenuItem menuItemG2 = mifVarA.g(yqb.menu_avatar_photo__delete);
            if (menuItemG2 != null) {
                if (this.I1 && this.H1.longValue() != 0) {
                    z = true;
                }
                menuItemG2.setVisible(z);
            }
        }
    }

    @Override // androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        SlideOutLayout slideOutLayout = (SlideOutLayout) layoutInflater.inflate(zrb.frg_profile_photo, viewGroup, false);
        ZoomableDraweeView zoomableDraweeView = (ZoomableDraweeView) slideOutLayout.findViewById(yqb.frg_profile_photo__iv_photo);
        z66 z66Var = new z66(h0());
        z66Var.l = jlc.j;
        z66Var.j = new u10(e0(), 0);
        Context contextE0 = e0();
        int i = zhc.v;
        z66Var.f = js.q(i, -1, contextE0);
        z66Var.h = js.q(i, -1, e0());
        z66Var.b = 0;
        zoomableDraweeView.setHierarchy(z66Var.a());
        zoomableDraweeView.setZoomEnabled(true);
        zoomableDraweeView.setOnTouchListener(new cg3(new GestureDetector(e0(), new tz(9, this)), 1));
        zoomableDraweeView.setListener(new xz(this, zoomableDraweeView, slideOutLayout, 11));
        ywa ywaVar = a06.a.get();
        ArrayList<String> arrayList = this.G1;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : arrayList) {
            try {
                fr6 fr6VarU = a06.u();
                tr6 tr6VarB = tr6.b(str);
                fr6VarU.getClass();
                arrayList2.add(new er6(fr6VarU, tr6VarB, str));
            } catch (Throwable th) {
                throw new RuntimeException(th);
            }
        }
        ywaVar.g = new nv6(arrayList2, false);
        ywaVar.i = true;
        ywaVar.l = zoomableDraweeView.getController();
        zoomableDraweeView.setController(ywaVar.a());
        slideOutLayout.setSlideOutListener(this);
        Z0(true);
        LayoutInflater.Factory factoryC0 = c0();
        mif mifVarA = factoryC0 instanceof yle ? ((yle) factoryC0).a() : null;
        if (mifVarA != null) {
            mifVarA.m();
        }
        return slideOutLayout;
    }

    @a1e
    public void onEvent(dk4 dk4Var) {
        long j = this.K1;
        long j2 = dk4Var.a;
        HashSet hashSet = this.w1;
        if (j == j2) {
            if (this.s1) {
                k1();
                a06.H(0, e0(), i0(cic.S2));
                return;
            } else {
                wx3.C(hashSet, dk4Var, true);
                return;
            }
        }
        if (this.L1 == j2) {
            if (this.s1) {
                k1();
                a06.E(e0(), cic.L2);
            } else {
                wx3.C(hashSet, dk4Var, false);
            }
        }
    }
}
