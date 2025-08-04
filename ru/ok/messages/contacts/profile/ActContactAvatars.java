package ru.ok.messages.contacts.profile;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;
import defpackage.a06;
import defpackage.a1e;
import defpackage.b;
import defpackage.b16;
import defpackage.c9c;
import defpackage.cic;
import defpackage.d5;
import defpackage.db4;
import defpackage.eja;
import defpackage.fd3;
import defpackage.hd0;
import defpackage.i16;
import defpackage.iu7;
import defpackage.j5;
import defpackage.jh0;
import defpackage.js;
import defpackage.k93;
import defpackage.kbf;
import defpackage.mif;
import defpackage.mnc;
import defpackage.o2a;
import defpackage.pn1;
import defpackage.rn3;
import defpackage.s5;
import defpackage.tg;
import defpackage.uae;
import defpackage.udd;
import defpackage.uj3;
import defpackage.vl;
import defpackage.vx5;
import defpackage.wce;
import defpackage.whc;
import defpackage.wx3;
import defpackage.xhc;
import defpackage.yj3;
import defpackage.yle;
import defpackage.yqb;
import defpackage.z06;
import defpackage.zhc;
import defpackage.zrb;
import defpackage.zt3;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class ActContactAvatars extends s5 implements kbf, b16, i16, z06, yle {
    public static final /* synthetic */ int l1 = 0;
    public ViewPager Z0;
    public rn3 a1;
    public FrgContactAvatarsLoader b1;
    public zt3 c1;
    public ArrayList d1;
    public final ArrayList e1 = new ArrayList();
    public int f1;
    public int g1;
    public int h1;
    public mif i1;
    public tg j1;
    public pn1 k1;

    @Override // defpackage.r5
    public final String Z() {
        return "AVATAR_PHOTO";
    }

    @Override // defpackage.yle
    public final mif a() {
        return this.i1;
    }

    @Override // defpackage.i16
    public final void c(boolean z, boolean z2, boolean z3) {
        if (z) {
            g0(null);
        } else {
            b0(null);
        }
        if (z) {
            this.j1.e((Toolbar) this.i1.b);
        } else {
            this.j1.r((Toolbar) this.i1.b);
        }
    }

    @Override // defpackage.i16
    public final void e() {
        c(((Toolbar) this.i1.b).getVisibility() != 0, true, false);
    }

    @Override // defpackage.i16
    public final boolean f() {
        return ((Toolbar) this.i1.b).getVisibility() == 0;
    }

    public final void j0(int i, List list) {
        udd.q("ru.ok.messages.contacts.profile.ActContactAvatars", "urls = " + list.size() + ", total = " + i);
        this.f1 = i;
        ArrayList arrayList = this.e1;
        arrayList.clear();
        arrayList.addAll(list);
        this.a1.d();
        this.Z0.post(new b(3, this));
    }

    @Override // defpackage.kbf
    public final void k(int i) {
    }

    public final void k0(int i) {
        if (this.f1 != 0) {
            if (i == -1) {
                i = 0;
            }
            this.i1.l((i + 1) + " " + getString(whc.B) + " " + this.f1);
        }
    }

    @Override // defpackage.kbf
    public final void m(int i) {
        udd.q("ru.ok.messages.contacts.profile.ActContactAvatars", "onPageSelected: " + i);
        this.h1 = i;
        k0(i);
        if (this.e1.size() - i < 3) {
            this.b1.s1();
        }
        ((o2a) vl.b()).b().f("AVATAR_PHOTO");
    }

    @Override // defpackage.r5, androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        FrgContactAvatarsLoader frgContactAvatarsLoader;
        super.onCreate(bundle);
        this.j1 = ((o2a) ((k93) this.O0.b)).c();
        getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        mif mifVarI0 = i0(zrb.act_contact_avatars);
        this.i1 = mifVarI0;
        Drawable drawableQ = js.q(zhc.Q, -1, this);
        Toolbar toolbar = (Toolbar) mifVarI0.b;
        if (toolbar != null) {
            toolbar.setOverflowIcon(drawableQ);
        }
        g0(null);
        int i = xhc.b;
        f0(getResources().getColor(i));
        getWindow().setNavigationBarColor(getResources().getColor(i));
        Toolbar toolbar2 = (Toolbar) this.i1.b;
        if (toolbar2 != null) {
            toolbar2.setBackgroundResource(i);
        }
        mif mifVar = this.i1;
        Drawable drawableQ2 = js.q(zhc.j, -1, this);
        Toolbar toolbar3 = (Toolbar) mifVar.b;
        if (toolbar3 != null) {
            toolbar3.setNavigationIcon(drawableQ2);
        }
        Drawable navigationIcon = ((Toolbar) this.i1.b).getNavigationIcon();
        if (navigationIcon != null) {
            js.D(navigationIcon, -1);
        }
        mif mifVar2 = this.i1;
        d5 d5Var = new d5(1, this);
        Toolbar toolbar4 = (Toolbar) mifVar2.b;
        if (toolbar4 != null) {
            toolbar4.setNavigationOnClickListener(d5Var);
        }
        TextView textView = (TextView) this.i1.o;
        if (textView != null) {
            textView.setTextColor(-1);
        }
        ViewPager viewPager = (ViewPager) findViewById(yqb.act_contact_profile__vp_pager);
        this.Z0 = viewPager;
        viewPager.b(new j5(this, 1));
        rn3 rn3Var = new rn3(P(), this.e1, ((o2a) ((k93) this.O0.b)).n().a.s() == getIntent().getLongExtra("ru.ok.tamtam.extra.CONTACT_ID", 0L), this.g1);
        this.a1 = rn3Var;
        this.Z0.setAdapter(rn3Var);
        if (bundle != null) {
            this.c1 = (zt3) bundle.getSerializable("ru.ok.tamtam.extra.REMOVE_REQUESTS");
            this.d1 = (ArrayList) bundle.getSerializable("ru.ok.tamtam.extra.MAKE_MAIN_REQUESTS");
            int i2 = bundle.getInt("ru.ok.tamtam.extra.MAIN_PHOTO_INDEX");
            this.g1 = i2;
            this.a1.k = i2;
            this.h1 = bundle.getInt("ru.ok.tamtam.extra.CURRENT_PAGE");
        }
        FrgContactAvatarsLoader frgContactAvatarsLoader2 = (FrgContactAvatarsLoader) P().E("ru.ok.messages.contacts.profile.FrgContactAvatarsLoader");
        this.b1 = frgContactAvatarsLoader2;
        if (frgContactAvatarsLoader2 == null) {
            this.h1 = 0;
            long longExtra = getIntent().getLongExtra("ru.ok.tamtam.extra.CONTACT_ID", 0L);
            if (longExtra == 0) {
                uj3 uj3Var = ((yj3) getIntent().getParcelableExtra("ru.ok.tamtam.extra.CONTACT_INFO")).a;
                frgContactAvatarsLoader = new FrgContactAvatarsLoader();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("ru.ok.tamtam.extra.CONTACT_INFO", new yj3(uj3Var));
                frgContactAvatarsLoader.Y0(bundle2);
            } else {
                FrgContactAvatarsLoader frgContactAvatarsLoader3 = new FrgContactAvatarsLoader();
                Bundle bundle3 = new Bundle();
                bundle3.putLong("ru.ok.tamtam.extra.CONTACT_ID", longExtra);
                frgContactAvatarsLoader3.Y0(bundle3);
                frgContactAvatarsLoader = frgContactAvatarsLoader3;
            }
            this.b1 = frgContactAvatarsLoader;
            vx5 vx5VarP = P();
            FrgContactAvatarsLoader frgContactAvatarsLoader4 = this.b1;
            vx5VarP.getClass();
            hd0 hd0Var = new hd0(vx5VarP);
            hd0Var.f(0, frgContactAvatarsLoader4, "ru.ok.messages.contacts.profile.FrgContactAvatarsLoader", 1);
            hd0Var.d(false);
        }
        ((o2a) vl.b()).b().f("AVATAR_PHOTO");
    }

    @a1e
    public void onEvent(c9c c9cVar) {
        zt3 zt3Var = this.c1;
        if (zt3Var == null || !zt3Var.contains(Long.valueOf(c9cVar.a))) {
            return;
        }
        FrgContactAvatarsLoader frgContactAvatarsLoader = this.b1;
        if (frgContactAvatarsLoader != null) {
            int i = frgContactAvatarsLoader.I1 - 1;
            frgContactAvatarsLoader.I1 = i;
            if (i <= 0) {
                i = 0;
            }
            frgContactAvatarsLoader.I1 = i;
        }
        this.c1.remove(Long.valueOf(c9cVar.a));
    }

    @Override // defpackage.r5, androidx.fragment.app.b, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.b1.N1 = null;
    }

    @Override // defpackage.r5, androidx.fragment.app.b, android.app.Activity
    public final void onResume() {
        super.onResume();
        FrgContactAvatarsLoader frgContactAvatarsLoader = this.b1;
        frgContactAvatarsLoader.N1 = this;
        if (frgContactAvatarsLoader.M1) {
            j0(frgContactAvatarsLoader.K1, frgContactAvatarsLoader.H1);
        }
        FrgContactAvatarsLoader frgContactAvatarsLoader2 = this.b1;
        j0(frgContactAvatarsLoader2.J1 + frgContactAvatarsLoader2.K1, frgContactAvatarsLoader2.H1);
        ((o2a) ((k93) this.O0.b)).m().f(mnc.AVATAR_VIEWER, eja.e);
    }

    @Override // defpackage.r5, defpackage.e83, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("ru.ok.tamtam.extra.REMOVE_REQUESTS", this.c1);
        bundle.putSerializable("ru.ok.tamtam.extra.MAKE_MAIN_REQUESTS", this.d1);
        bundle.putInt("ru.ok.tamtam.extra.MAIN_PHOTO_INDEX", this.g1);
        bundle.putInt("ru.ok.tamtam.extra.CURRENT_PAGE", this.h1);
    }

    @Override // defpackage.kbf
    public final void q(int i, float f) {
    }

    @Override // defpackage.r5, defpackage.the
    public final wce t() {
        return db4.e0;
    }

    @a1e
    public void onEvent(jh0 jh0Var) {
        ArrayList arrayList;
        long j = jh0Var.a;
        zt3 zt3Var = this.c1;
        if ((zt3Var == null || !zt3Var.contains(Long.valueOf(j))) && ((arrayList = this.d1) == null || !arrayList.contains(Long.valueOf(j)))) {
            return;
        }
        if (this.T0) {
            zt3 zt3Var2 = this.c1;
            uae uaeVar = jh0Var.b;
            long j2 = jh0Var.a;
            if (zt3Var2 != null && zt3Var2.contains(Long.valueOf(j2))) {
                this.c1.remove(Long.valueOf(j2));
                if (iu7.F(uaeVar.b)) {
                    return;
                }
                a06.H(1, this, getString(cic.i));
                return;
            }
            ArrayList arrayList2 = this.d1;
            if (arrayList2 == null || !arrayList2.contains(Long.valueOf(j2))) {
                return;
            }
            this.d1.remove(Long.valueOf(j2));
            if (iu7.F(uaeVar.b)) {
                return;
            }
            a06.H(1, this, getString(cic.i));
            return;
        }
        wx3.C(this.U0, jh0Var, false);
    }

    @a1e
    public void onEvent(fd3 fd3Var) {
        if (this.T0) {
            throw null;
        }
    }
}
