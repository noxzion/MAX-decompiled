package ru.ok.messages.media.mediabar;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.a06;
import defpackage.a6;
import defpackage.al7;
import defpackage.at7;
import defpackage.c6;
import defpackage.cic;
import defpackage.d5;
import defpackage.d6;
import defpackage.dh4;
import defpackage.e6;
import defpackage.eaf;
import defpackage.eja;
import defpackage.f16;
import defpackage.f3f;
import defpackage.f6;
import defpackage.f94;
import defpackage.ge9;
import defpackage.hhd;
import defpackage.i16;
import defpackage.jlc;
import defpackage.js;
import defpackage.js4;
import defpackage.jw3;
import defpackage.k93;
import defpackage.kp;
import defpackage.kpa;
import defpackage.l03;
import defpackage.l10;
import defpackage.lwc;
import defpackage.lz7;
import defpackage.mi2;
import defpackage.mif;
import defpackage.mn;
import defpackage.mnc;
import defpackage.nd4;
import defpackage.nd9;
import defpackage.nn4;
import defpackage.nwc;
import defpackage.o2a;
import defpackage.o3;
import defpackage.o46;
import defpackage.o88;
import defpackage.od9;
import defpackage.p0e;
import defpackage.pwc;
import defpackage.q87;
import defpackage.q98;
import defpackage.qk7;
import defpackage.r1g;
import defpackage.r7e;
import defpackage.r98;
import defpackage.rwc;
import defpackage.s5;
import defpackage.s87;
import defpackage.t98;
import defpackage.t9f;
import defpackage.tg;
import defpackage.tic;
import defpackage.tk7;
import defpackage.ty7;
import defpackage.udd;
import defpackage.urd;
import defpackage.uw9;
import defpackage.vd9;
import defpackage.vx3;
import defpackage.vz1;
import defpackage.wce;
import defpackage.wcf;
import defpackage.wf8;
import defpackage.whc;
import defpackage.wk7;
import defpackage.wz1;
import defpackage.xi4;
import defpackage.xz1;
import defpackage.yle;
import defpackage.yqb;
import defpackage.z40;
import defpackage.z5;
import defpackage.zbf;
import defpackage.ze9;
import defpackage.zg4;
import defpackage.zhc;
import defpackage.zrb;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import ru.ok.messages.media.crop.ActTamCropImage;
import ru.ok.messages.media.mediabar.ActLocalMedias;
import ru.ok.messages.media.mediabar.MediaBarPreviewLayout;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerDialogFragment;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public class ActLocalMedias extends s5 implements i16, f16, yle, lz7, View.OnSystemUiVisibilityChangeListener, q87, nwc, lwc, nd9, r98, ty7 {
    public static final /* synthetic */ int w1 = 0;
    public String b1;
    public qk7 c1;
    public o88 d1;
    public ViewPager2 g1;
    public mif h1;
    public View i1;
    public MediaBarPreviewLayout j1;
    public s87 k1;
    public xi4 l1;
    public vd9 m1;
    public ze9 n1;
    public q98 o1;
    public q98 p1;
    public Toast q1;
    public wf8 s1;
    public final ArrayList Z0 = new ArrayList();
    public int a1 = 0;
    public boolean e1 = true;
    public boolean f1 = true;
    public boolean r1 = true;
    public o3 t1 = null;
    public final r7e u1 = new r7e(new c6(0, this));
    public final d6 v1 = new d6(this, 0);

    @Override // defpackage.nwc
    public final void B1(Set set) {
        s0();
    }

    @Override // defpackage.r5
    public final String Z() {
        return "LOCAL_MEDIA_VIEWER";
    }

    @Override // defpackage.yle
    public final mif a() {
        return this.h1;
    }

    @Override // defpackage.r98
    public final q98 b() {
        if (this.o1 == null) {
            this.o1 = ((o2a) ((k93) this.O0.b)).k().m(t98.c, new z40(true, false, false));
        }
        return this.o1;
    }

    @Override // defpackage.i16
    public final void c(boolean z, boolean z2, boolean z3) {
        this.e1 = z;
        xi4 xi4Var = this.l1;
        if (xi4Var != null && !xi4Var.h()) {
            this.l1.f();
            this.l1 = null;
        }
        if (!z) {
            u0(z3);
            vx3.y(this);
            this.l1 = at7.Q(new z5(this, 4), 100L);
        } else {
            if (this.f1) {
                u0(z3);
                return;
            }
            g0(this);
            getWindow().getDecorView().post(new z5(this, 3));
            if (p0e.M(Build.BRAND, "meizu", true)) {
                u0(z3);
            }
        }
    }

    @Override // defpackage.r5
    public final void c0(int i, int i2, Intent intent) {
        ArrayList arrayList = this.Z0;
        if (arrayList.isEmpty()) {
            return;
        }
        tk7 tk7Var = (tk7) arrayList.get(this.a1);
        if (i == 1) {
            if (i2 == -1) {
                long longExtra = intent.getLongExtra("ru.ok.tamtam.extra.START_POSITION", 0L);
                long longExtra2 = intent.getLongExtra("ru.ok.tamtam.extra.END_POSITION", 0L);
                String stringExtra = intent.getStringExtra("ru.ok.tamtam.extra.THUMBNAIL_URI");
                vd9 vd9Var = this.m1;
                l10 l10VarA = vd9Var.x0.a();
                float f = vd9Var.w0;
                l10VarA.b = longExtra / f;
                l10VarA.c = longExtra2 / f;
                vd9Var.x0 = new f3f(l10VarA);
                vd9Var.e2();
                tk7 tk7Var2 = vd9Var.X;
                pwc pwcVar = vd9Var.A0;
                pwcVar.a(tk7Var2, pwcVar.a.size());
                rwc rwcVarH = pwcVar.h(tk7Var2);
                if (rwcVarH != null) {
                    rwcVarH.d = stringExtra;
                    Iterator it = pwcVar.g.iterator();
                    while (it.hasNext()) {
                        ((lwc) it.next()).j(rwcVarH);
                    }
                }
                if (tk7Var != null) {
                    FrgLocalMedia frgLocalMediaF = this.d1.F(tk7Var.b);
                    if (frgLocalMediaF instanceof FrgLocalVideo) {
                        ((FrgLocalVideo) frgLocalMediaF).w1();
                    }
                    this.t1 = new xz1(tk7Var, stringExtra);
                }
            }
        } else if (i == 2) {
            if (i2 == -1) {
                Uri uri = (Uri) intent.getParcelableExtra("ru.ok.tamtam.extra.RESULT_URI");
                Uri uri2 = (Uri) intent.getParcelableExtra("ru.ok.tamtam.extra.ADDITIONAL_RESULT_URI");
                jw3 jw3Var = (jw3) intent.getParcelableExtra("ru.ok.tamtam.extra.CROP_STATE");
                if (uri != null) {
                    vd9 vd9Var2 = this.m1;
                    kpa kpaVar = vd9Var2.y0;
                    mif mifVarC = kpaVar != null ? kpaVar.c() : new mif();
                    kpa kpaVar2 = vd9Var2.y0;
                    if (kpaVar2 == null || kpaVar2.X == null) {
                        mifVarC.c = jw3Var;
                    } else {
                        mifVarC.X = null;
                        mifVarC.c = null;
                    }
                    if (uri2 != null) {
                        mifVarC.b = uri2;
                        mifVarC.Y = uri;
                    } else {
                        mifVarC.b = uri;
                    }
                    if (jw3Var == null) {
                        mifVarC.b = null;
                    }
                    vd9Var2.y0 = mifVarC.d();
                    vd9Var2.d2();
                    tk7 tk7Var3 = vd9Var2.X;
                    pwc pwcVar2 = vd9Var2.A0;
                    boolean zJ = pwcVar2.j(tk7Var3);
                    boolean z = vd9Var2.E0;
                    if (!zJ && z) {
                        vd9Var2.c2();
                    }
                    if (pwcVar2.j(vd9Var2.X) && !z) {
                        vd9Var2.c2();
                    }
                    vd9Var2.f2(new od9(vd9Var2, 5));
                    vd9Var2.f2(new od9(vd9Var2, 4));
                    tk7 tk7Var4 = (tk7) arrayList.get(this.a1);
                    if (tk7Var4 != null) {
                        this.t1 = new vz1(tk7Var4, uri);
                    }
                } else {
                    udd.t("ru.ok.messages.media.mediabar.ActLocalMedias", "crop", new HandledException("no crop result data").getMessage());
                    a06.H(1, this, getString(cic.i));
                    finish();
                }
            }
        } else if (i == 3 && i2 == -1) {
            Uri uri3 = (Uri) intent.getParcelableExtra("photo_editor:result_uri");
            js4 js4Var = (js4) intent.getParcelableExtra("photo_editor:editor_state");
            vd9 vd9Var3 = this.m1;
            kpa kpaVar3 = vd9Var3.y0;
            mif mifVarC2 = kpaVar3 != null ? kpaVar3.c() : new mif();
            mifVarC2.X = uri3;
            mifVarC2.o = js4Var;
            vd9Var3.y0 = mifVarC2.d();
            vd9Var3.d2();
            vd9Var3.f2(new od9(vd9Var3, 0));
            if (tk7Var != null) {
                this.t1 = new wz1(tk7Var, uri3);
            }
        }
        s0();
    }

    @Override // defpackage.r5
    public final void d0() {
        Intent intent = getIntent();
        if (intent == null || intent.getBooleanExtra("ru.ok.tamtam.extra.PROFILE_CREATION", false)) {
            return;
        }
        super.d0();
    }

    @Override // defpackage.i16
    public final void e() {
        c(!this.e1, true, false);
    }

    @Override // defpackage.i16
    public final boolean f() {
        return this.e1;
    }

    @Override // defpackage.r5, android.app.Activity
    public final void finish() {
        ((o2a) ((k93) this.O0.b)).m().f(mnc.CHAT_ATTACH_PICKER, eja.e);
        pwc pwcVar = l0().f;
        pwcVar.getClass();
        Iterator it = new ArrayList(pwcVar.a).iterator();
        while (it.hasNext()) {
            ((rwc) it.next()).e = false;
        }
        MediaBarPreviewLayout mediaBarPreviewLayout = this.j1;
        Pair<Integer, Integer> scrollPosition = mediaBarPreviewLayout != null ? mediaBarPreviewLayout.getScrollPosition() : new Pair<>(0, 0);
        Intent intent = new Intent();
        intent.putExtra("ru.ok.tamtam.extra.PREVIEW_LAYOUT_SCROLL_POSITION", (Serializable) scrollPosition.first);
        intent.putExtra("ru.ok.tamtam.extra.PREVIEW_LAYOUT_SCROLL_OFFSET", (Serializable) scrollPosition.second);
        intent.putExtra("ru.ok.tamtam.extra.EXTRA_CHANGE_LOCAL_MEDIA_RESULT", this.t1);
        setResult(0, intent);
        super.finish();
    }

    @Override // defpackage.r98
    public final q98 i() {
        if (this.p1 == null) {
            this.p1 = ((o2a) ((k93) this.O0.b)).k().m(t98.a, new z40(false, true, true));
        }
        return this.p1;
    }

    @Override // defpackage.lwc
    public final void j(rwc rwcVar) {
        s0();
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0005  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ru.ok.messages.media.mediabar.FrgLocalMedia j0() {
        /*
            r4 = this;
            androidx.viewpager2.widget.ViewPager2 r0 = r4.g1
            r1 = 0
            if (r0 != 0) goto L7
        L5:
            r0 = r1
            goto L1d
        L7:
            int r0 = r0.getCurrentItem()
            if (r0 < 0) goto L5
            java.util.ArrayList r2 = r4.Z0
            int r3 = r2.size()
            int r3 = r3 + (-1)
            if (r0 > r3) goto L5
            java.lang.Object r0 = r2.get(r0)
            tk7 r0 = (defpackage.tk7) r0
        L1d:
            if (r0 == 0) goto L28
            o88 r4 = r4.d1
            long r0 = r0.b
            ru.ok.messages.media.mediabar.FrgLocalMedia r4 = r4.F(r0)
            return r4
        L28:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.media.mediabar.ActLocalMedias.j0():ru.ok.messages.media.mediabar.FrgLocalMedia");
    }

    public final void k0() {
        udd.q("ru.ok.messages.media.mediabar.ActLocalMedias", "endTransition: onStart");
        if (this.j1.getVisibility() != 0) {
            udd.q("ru.ok.messages.media.mediabar.ActLocalMedias", "endTransition: bottom visible");
            if (this.c1.a) {
                MediaBarPreviewLayout mediaBarPreviewLayout = this.j1;
                mediaBarPreviewLayout.Z0.h();
                mediaBarPreviewLayout.setTranslationY(0.0f);
                mediaBarPreviewLayout.setVisibility(0);
            }
            q0();
        }
        if (((Toolbar) this.h1.b).getVisibility() != 0) {
            udd.q("ru.ok.messages.media.mediabar.ActLocalMedias", "endTransition: top visible");
            Toolbar toolbar = (Toolbar) this.h1.b;
            if (toolbar != null) {
                toolbar.setVisibility(0);
            }
        }
    }

    public final wk7 l0() {
        return ((o2a) ((k93) this.O0.b)).j();
    }

    public final void m0() {
        ArrayList arrayList = this.Z0;
        if (arrayList.size() == 0) {
            return;
        }
        int iMax = Math.max(this.a1, 0);
        this.a1 = iMax;
        if (iMax >= arrayList.size()) {
            this.a1 = arrayList.size() - 1;
        }
        this.m1.a2((tk7) arrayList.get(this.a1));
    }

    public final void n0() {
        int iOrdinal = ((mi2) this.u1.getValue()).ordinal();
        if (iOrdinal == 0) {
            p0(null);
        } else {
            if (iOrdinal != 1) {
                return;
            }
            ScheduledSendPickerDialogFragment.q1("ru.ok.messages.media.mediabar.ActLocalMedias", P(), this, new a6(0, this));
            ScheduledSendPickerDialogFragment.r1("ru.ok.messages.media.mediabar.ActLocalMedias", P());
        }
    }

    public final void o0(boolean z, boolean z2) throws Resources.NotFoundException {
        if (z) {
            ((al7) this.o1).s(1.0f);
            if (z2) {
                int i = cic.G2;
                Toast toast = this.q1;
                if (toast != null) {
                    toast.cancel();
                }
                Toast toastMakeText = Toast.makeText(this, i, 0);
                this.q1 = toastMakeText;
                toastMakeText.show();
                return;
            }
            return;
        }
        ((al7) this.o1).u();
        if (z2) {
            int i2 = cic.E2;
            Toast toast2 = this.q1;
            if (toast2 != null) {
                toast2.cancel();
            }
            Toast toastMakeText2 = Toast.makeText(this, i2, 0);
            this.q1 = toastMakeText2;
            toastMakeText2.show();
        }
    }

    @Override // defpackage.r5, defpackage.e83, android.app.Activity
    public final void onBackPressed() {
        if (!this.c1.y0) {
            pwc pwcVar = l0().f;
            pwcVar.a.clear();
            pwcVar.n();
            pwcVar.b.clear();
            if (((kp) pwcVar.h).g.getBoolean("app.send.media.as.collage", true)) {
                pwcVar.l = 3;
            } else {
                pwcVar.l = 1;
            }
        }
        super.onBackPressed();
    }

    @Override // defpackage.im, defpackage.e83, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) throws IllegalAccessException, NoSuchMethodException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Toolbar toolbar;
        super.onConfigurationChanged(configuration);
        mif mifVar = this.h1;
        if (mifVar != null && (toolbar = (Toolbar) mifVar.b) != null) {
            mn mnVar = (mn) mifVar.a;
            if (mnVar.M() != null) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = dh4.a(mnVar.M());
                toolbar.setLayoutParams(layoutParams);
            }
        }
        q0();
        s87 s87Var = this.k1;
        s87Var.getClass();
        int i = configuration.orientation;
        if (i != s87Var.c) {
            s87Var.c = i;
            s87Var.b.o = 0;
        }
        at7.Q(new z5(this, 0), 300L);
    }

    @Override // defpackage.r5, androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i = 2;
        super.onCreate(bundle);
        getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        this.o1 = b();
        this.p1 = i();
        if (bundle != null) {
            al7 al7Var = (al7) this.o1;
            al7Var.h = bundle.getFloat(al7Var.b("MediaPlayerController.Volume"));
            al7Var.i = bundle.getBoolean(al7Var.b("MediaPlayerController.Looping"));
            al7Var.j = bundle.getBoolean(al7Var.b("MediaPlayerController.PlayWhenReady"));
            al7 al7Var2 = (al7) this.p1;
            al7Var2.h = bundle.getFloat(al7Var2.b("MediaPlayerController.Volume"));
            al7Var2.i = bundle.getBoolean(al7Var2.b("MediaPlayerController.Looping"));
            al7Var2.j = bundle.getBoolean(al7Var2.b("MediaPlayerController.PlayWhenReady"));
        }
        this.h1 = i0(zrb.act_local_medias);
        if (!urd.k(this)) {
            finish();
            return;
        }
        s87 s87Var = new s87(getWindow().getDecorView(), this);
        this.k1 = s87Var;
        this.a.a(s87Var);
        this.c1 = (qk7) getIntent().getParcelableExtra("ru.ok.tamtam.extra.OPTIONS");
        f0(t().L);
        mif mifVar = this.h1;
        d5 d5Var = new d5(i, this);
        Toolbar toolbar = (Toolbar) mifVar.b;
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(d5Var);
        }
        mif mifVar2 = this.h1;
        int i2 = zhc.j;
        int i3 = ((wce) mifVar2.c).w;
        Toolbar toolbar2 = (Toolbar) mifVar2.b;
        if (toolbar2 != null) {
            toolbar2.setNavigationIcon(i2);
            Drawable navigationIcon = toolbar2.getNavigationIcon();
            if (navigationIcon != null) {
                js.D(navigationIcon, i3);
            }
        }
        mif mifVar3 = this.h1;
        int i4 = this.s1.w;
        Drawable navigationIcon2 = ((Toolbar) mifVar3.b).getNavigationIcon();
        if (navigationIcon2 != null) {
            js.D(navigationIcon2, i4);
        }
        mif mifVar4 = this.h1;
        int i5 = this.s1.N;
        Toolbar toolbar3 = (Toolbar) mifVar4.b;
        if (toolbar3 != null) {
            toolbar3.setBackgroundColor(i5);
        }
        mif mifVar5 = this.h1;
        int i6 = this.s1.F;
        TextView textView = (TextView) mifVar5.o;
        if (textView != null) {
            textView.setTextColor(i6);
        }
        mif mifVar6 = this.h1;
        int i7 = ((zg4) this.O0.c).a;
        Toolbar toolbar4 = (Toolbar) mifVar6.b;
        if (toolbar4 != null) {
            WeakHashMap weakHashMap = eaf.a;
            t9f.s(toolbar4, i7);
        }
        qk7 qk7Var = this.c1;
        this.b1 = qk7Var.X;
        if (bundle == null) {
            this.a1 = qk7Var.Z;
        } else {
            this.a1 = bundle.getInt("ru.ok.tamtam.extra.SELECTED_POS", 0);
            this.e1 = bundle.getBoolean("ru.ok.tamtam.extra.UI_VISIBILITY", true);
        }
        ArrayList arrayList = this.Z0;
        arrayList.addAll(l0().a(this.b1));
        MediaBarPreviewLayout mediaBarPreviewLayout = (MediaBarPreviewLayout) findViewById(yqb.act_local_medias__preview);
        this.j1 = mediaBarPreviewLayout;
        mediaBarPreviewLayout.setShouldApplyHighlight(hhd.f(this.b1, "SELECTED_MEDIA_ALBUM"));
        this.j1.setMessageEdit(this.c1.b);
        this.j1.setFullScreen(true);
        this.j1.setListener(this);
        this.j1.N0.setVisibility(8);
        this.j1.setChatMode((mi2) this.u1.getValue());
        MediaBarPreviewLayout mediaBarPreviewLayout2 = this.j1;
        ((o2a) ((k93) this.O0.b)).n().b.getClass();
        mediaBarPreviewLayout2.setAnimojisEnabled(a06.s(3, Collections.emptySet()));
        if (!this.c1.a) {
            this.j1.setVisibility(8);
        }
        View viewFindViewById = findViewById(yqb.act_local_medias__fl_root);
        this.n1 = new ze9(viewFindViewById.getContext(), (ViewStub) viewFindViewById.findViewById(yqb.act_local_medias__vs_toolbox), ((o2a) ((k93) this.O0.b)).c());
        k93 k93Var = (k93) this.O0.b;
        ze9 ze9Var = this.n1;
        qk7 qk7Var2 = this.c1;
        o2a o2aVar = (o2a) k93Var;
        this.m1 = new vd9(ze9Var, this, qk7Var2.a, qk7Var2.c, o2aVar.b(), o2aVar.j().f, o2aVar.h(), new f94(this), o2aVar.g(), o2aVar.n().c.p());
        this.i1 = findViewById(yqb.act_local_medias__vs_toolbox);
        s0();
        m0();
        this.g1 = (ViewPager2) findViewById(yqb.act_local_medias__view_pager);
        this.d1 = new o88(this, arrayList, this.c1);
        this.g1.b(this.v1);
        this.g1.setOffscreenPageLimit(2);
        this.g1.setAdapter(this.d1);
        if (r1g.c(this.b1, "SELECTED_MEDIA_ALBUM")) {
            this.g1.b(new d6(this, 1));
            rwc rwcVarI = l0().f.i(this.a1);
            if (rwcVarI != null) {
                rwcVarI.e = true;
            }
        }
        this.g1.e(this.a1, false);
        t0(this.a1);
        s0();
        MediaBarPreviewLayout mediaBarPreviewLayout3 = this.j1;
        qk7 qk7Var3 = this.c1;
        int i8 = qk7Var3.z0;
        RecyclerView recyclerView = mediaBarPreviewLayout3.O0;
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            ((LinearLayoutManager) recyclerView.getLayoutManager()).n1(i8, qk7Var3.A0);
        }
        if (getIntent().getBooleanExtra("ru.ok.tamtam.extra.WITH_TRANSITION", false)) {
            Toolbar toolbar5 = (Toolbar) this.h1.b;
            if (toolbar5 != null) {
                toolbar5.setVisibility(4);
            }
            jlc jlcVar = jlc.g;
            jlc jlcVar2 = jlc.j;
            TransitionSet transitionSetB = nn4.b(jlcVar, jlcVar2);
            Rect rect = this.c1.w0;
            if (rect != null) {
                transitionSetB.addTransition(new l03(rect, true));
            }
            transitionSetB.addTransition(new nn4(jlcVar, jlcVar2));
            setEnterSharedElementCallback(new e6(this, rect));
            transitionSetB.addListener((Transition.TransitionListener) new f6(0, this));
            transitionSetB.setDuration(((o2a) ((k93) this.O0.b)).c().a.b());
            getWindow().setSharedElementEnterTransition(transitionSetB);
            postponeEnterTransition();
            ViewPager2 viewPager2 = this.g1;
            z5 z5Var = new z5(this, 1);
            ViewTreeObserver viewTreeObserver = viewPager2.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new wcf(viewTreeObserver, z5Var));
            TransitionSet transitionSetB2 = nn4.b(jlcVar2, jlcVar);
            if (rect != null) {
                transitionSetB2.addTransition(new l03(rect, false));
            }
            transitionSetB2.setDuration(((o2a) ((k93) this.O0.b)).c().a.b());
            getWindow().setSharedElementReturnTransition(transitionSetB2);
        } else {
            k0();
        }
        g0(null);
    }

    @Override // defpackage.r5, defpackage.im, androidx.fragment.app.b, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.o1 != null) {
            ((o2a) ((k93) this.O0.b)).k().r(this.o1);
        }
        if (this.p1 != null) {
            ((o2a) ((k93) this.O0.b)).k().r(this.p1);
        }
        ViewPager2 viewPager2 = this.g1;
        if (viewPager2 != null) {
            viewPager2.g(this.v1);
        }
        Toast toast = this.q1;
        if (toast != null) {
            toast.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    @defpackage.a1e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onEvent(defpackage.xk7 r10) {
        /*
            r9 = this;
            java.lang.String r0 = r10.b
            java.lang.String r1 = r9.b1
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lb4
            boolean r0 = r9.T0
            r1 = 1
            if (r0 != 0) goto L15
            java.util.HashSet r9 = r9.U0
            defpackage.wx3.C(r9, r10, r1)
            return
        L15:
            wk7 r10 = r9.l0()
            java.lang.String r0 = r9.b1
            java.util.List r10 = r10.a(r0)
            int r0 = r10.size()
            if (r0 != 0) goto L29
            r9.finish()
            return
        L29:
            java.util.ArrayList r0 = r9.Z0
            int r2 = r0.size()
            int r3 = r10.size()
            if (r3 != r2) goto L36
            return
        L36:
            r9.s0()
            int r2 = r9.a1
            int r3 = r0.size()
            if (r2 < r3) goto L43
            goto Lb4
        L43:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r0)
            r0.clear()
            r0.addAll(r10)
            o88 r3 = new o88
            qk7 r4 = r9.c1
            r3.<init>(r9, r0, r4)
            r9.d1 = r3
            androidx.viewpager2.widget.ViewPager2 r0 = r9.g1
            r0.setAdapter(r3)
            int r0 = r9.a1
            int r3 = r10.size()
            if (r0 < r3) goto L6a
            int r10 = r10.size()
            int r10 = r10 - r1
            goto La5
        L6a:
            int r3 = r2.size()
            int r3 = r3 + r1
            int r4 = r10.size()
            if (r3 != r4) goto L78
            int r10 = r0 + 1
            goto La5
        L78:
            java.lang.Object r0 = defpackage.o23.Y(r0, r2)
            tk7 r0 = (defpackage.tk7) r0
            r1 = 0
            if (r0 != 0) goto L83
        L81:
            r10 = r1
            goto La5
        L83:
            java.util.Iterator r10 = r10.iterator()
            r2 = r1
        L88:
            boolean r3 = r10.hasNext()
            r4 = -1
            if (r3 == 0) goto La2
            java.lang.Object r3 = r10.next()
            tk7 r3 = (defpackage.tk7) r3
            long r5 = r3.b
            long r7 = r0.b
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 != 0) goto L9f
            r10 = r2
            goto La3
        L9f:
            int r2 = r2 + 1
            goto L88
        La2:
            r10 = r4
        La3:
            if (r10 == r4) goto L81
        La5:
            r9.a1 = r10
            androidx.viewpager2.widget.ViewPager2 r0 = r9.g1
            r0.setCurrentItem(r10)
            r9.m0()
            int r10 = r9.a1
            r9.t0(r10)
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.media.mediabar.ActLocalMedias.onEvent(xk7):void");
    }

    @Override // defpackage.r5, androidx.fragment.app.b, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.o1 != null) {
            ((o2a) ((k93) this.O0.b)).k().n(this.o1);
        }
        if (this.p1 != null) {
            ((o2a) ((k93) this.O0.b)).k().n(this.p1);
        }
    }

    @Override // defpackage.r5, androidx.fragment.app.b, android.app.Activity
    public final void onResume() {
        tk7 tk7Var;
        super.onResume();
        ((o2a) ((k93) this.O0.b)).m().f(mnc.CHAT_ATTACH_PICKER_MEDIA_VIEWER, eja.e);
        q0();
        if (this.o1 != null) {
            ((o2a) ((k93) this.O0.b)).k().k(this.o1);
        }
        if (this.p1 != null) {
            ((o2a) ((k93) this.O0.b)).k().k(this.p1);
        }
        if (!this.r1) {
            c(this.e1, false, false);
        }
        this.r1 = false;
        ArrayList arrayList = this.Z0;
        if (arrayList.size() == 0 || (tk7Var = (tk7) arrayList.get(this.a1)) == null) {
            return;
        }
        FrgLocalMedia frgLocalMediaF = this.d1.F(tk7Var.b);
        if (frgLocalMediaF instanceof FrgLocalVideo) {
            ((FrgLocalVideo) frgLocalMediaF).w1();
        }
    }

    @Override // defpackage.r5, defpackage.e83, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ru.ok.tamtam.extra.SELECTED_POS", this.a1);
        bundle.putBoolean("ru.ok.tamtam.extra.UI_VISIBILITY", this.e1);
        q98 q98Var = this.o1;
        if (q98Var != null) {
            al7 al7Var = (al7) q98Var;
            bundle.putFloat(al7Var.b("MediaPlayerController.Volume"), al7Var.h);
            bundle.putBoolean(al7Var.b("MediaPlayerController.Looping"), al7Var.i);
            bundle.putBoolean(al7Var.b("MediaPlayerController.PlayWhenReady"), al7Var.j);
        }
        q98 q98Var2 = this.p1;
        if (q98Var2 != null) {
            al7 al7Var2 = (al7) q98Var2;
            bundle.putFloat(al7Var2.b("MediaPlayerController.Volume"), al7Var2.h);
            bundle.putBoolean(al7Var2.b("MediaPlayerController.Looping"), al7Var2.i);
            bundle.putBoolean(al7Var2.b("MediaPlayerController.PlayWhenReady"), al7Var2.j);
        }
    }

    @Override // defpackage.r5, defpackage.im, androidx.fragment.app.b, android.app.Activity
    public final void onStart() {
        super.onStart();
        pwc pwcVar = l0().f;
        pwcVar.c.add(this);
        pwcVar.g.add(this);
        vd9 vd9Var = this.m1;
        tk7 tk7Var = vd9Var.X;
        if (tk7Var != null) {
            vd9Var.a2(tk7Var);
        }
        pwc pwcVar2 = vd9Var.A0;
        pwcVar2.c.add(vd9Var);
        pwcVar2.d.add(vd9Var);
        pwcVar2.f.add(vd9Var);
    }

    @Override // defpackage.r5, defpackage.im, androidx.fragment.app.b, android.app.Activity
    public final void onStop() {
        super.onStop();
        pwc pwcVar = l0().f;
        pwcVar.c.remove(this);
        pwcVar.g.remove(this);
        vd9 vd9Var = this.m1;
        pwc pwcVar2 = vd9Var.A0;
        pwcVar2.c.remove(vd9Var);
        pwcVar2.d.remove(vd9Var);
        pwcVar2.f.remove(vd9Var);
        tic.b(vd9Var.G0);
        tic.b(vd9Var.H0);
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i) {
        boolean z = i == 0 || i == 2;
        this.f1 = z;
        if (this.e1 && z) {
            this.l1 = at7.Q(new z5(this, 2), 100L);
        }
    }

    public final void p0(nd4 nd4Var) {
        ArrayList arrayList = this.Z0;
        if (arrayList.isEmpty()) {
            return;
        }
        if (l0().f.b() == 0 && !this.c1.b && j0() != null) {
            this.m1.c2();
        }
        Intent intent = new Intent();
        intent.putExtra("act:local_medias:send_result", (Parcelable) arrayList.get(this.a1));
        intent.putExtra("act:local_medias:delayed_attrs", nd4Var);
        setResult(-1, intent);
        if (!this.c1.a) {
            Y();
            return;
        }
        pwc pwcVar = l0().f;
        pwcVar.getClass();
        Iterator it = new ArrayList(pwcVar.a).iterator();
        while (it.hasNext()) {
            ((rwc) it.next()).e = false;
        }
        super.finish();
    }

    public final void q0() {
        MediaBarPreviewLayout mediaBarPreviewLayout = this.j1;
        if (mediaBarPreviewLayout != null) {
            if (this.c1.a) {
                final int i = 0;
                uw9 uw9Var = new uw9(this) { // from class: b6
                    public final /* synthetic */ ActLocalMedias b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.uw9
                    public final nsf M(View view, nsf nsfVar) {
                        switch (i) {
                            case 0:
                                MediaBarPreviewLayout mediaBarPreviewLayout2 = this.b.j1;
                                int iB = nsfVar.b();
                                int iC = nsfVar.c();
                                int iA = nsfVar.a();
                                View view2 = mediaBarPreviewLayout2.M0;
                                at7.D(view2, iB);
                                View view3 = mediaBarPreviewLayout2.L0;
                                at7.D(view3, iB);
                                at7.C(view2, iC);
                                at7.C(view3, iC);
                                at7.h(mediaBarPreviewLayout2, 0);
                                at7.e(mediaBarPreviewLayout2, iA);
                                break;
                            default:
                                View view4 = this.b.i1;
                                int iA2 = nsfVar.a();
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view4.getLayoutParams();
                                if (marginLayoutParams.bottomMargin != iA2) {
                                    marginLayoutParams.bottomMargin = iA2;
                                    view4.setLayoutParams(marginLayoutParams);
                                    break;
                                }
                                break;
                        }
                        return nsfVar;
                    }
                };
                WeakHashMap weakHashMap = eaf.a;
                t9f.u(mediaBarPreviewLayout, uw9Var);
                this.j1.post(new z5(this, 5));
                return;
            }
            View view = this.i1;
            final int i2 = 1;
            uw9 uw9Var2 = new uw9(this) { // from class: b6
                public final /* synthetic */ ActLocalMedias b;

                {
                    this.b = this;
                }

                @Override // defpackage.uw9
                public final nsf M(View view2, nsf nsfVar) {
                    switch (i2) {
                        case 0:
                            MediaBarPreviewLayout mediaBarPreviewLayout2 = this.b.j1;
                            int iB = nsfVar.b();
                            int iC = nsfVar.c();
                            int iA = nsfVar.a();
                            View view22 = mediaBarPreviewLayout2.M0;
                            at7.D(view22, iB);
                            View view3 = mediaBarPreviewLayout2.L0;
                            at7.D(view3, iB);
                            at7.C(view22, iC);
                            at7.C(view3, iC);
                            at7.h(mediaBarPreviewLayout2, 0);
                            at7.e(mediaBarPreviewLayout2, iA);
                            break;
                        default:
                            View view4 = this.b.i1;
                            int iA2 = nsfVar.a();
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view4.getLayoutParams();
                            if (marginLayoutParams.bottomMargin != iA2) {
                                marginLayoutParams.bottomMargin = iA2;
                                view4.setLayoutParams(marginLayoutParams);
                                break;
                            }
                            break;
                    }
                    return nsfVar;
                }
            };
            WeakHashMap weakHashMap2 = eaf.a;
            t9f.u(view, uw9Var2);
            this.j1.post(new z5(this, 6));
        }
    }

    public final void r0(Uri uri, File file, Uri uri2, File file2, jw3 jw3Var) {
        Uri uriFromFile = Uri.fromFile(file);
        Uri uriFromFile2 = file2 != null ? Uri.fromFile(file2) : null;
        Intent intent = new Intent(this, (Class<?>) ActTamCropImage.class);
        intent.putExtra("ru.ok.tamtam.extra.SOURCE_URI", uri);
        intent.putExtra("ru.ok.tamtam.extra.RESULT_URI", uriFromFile);
        intent.putExtra("ru.ok.tamtam.extra.ADDITIONAL_SOURCE_URI", uri2);
        intent.putExtra("ru.ok.tamtam.extra.ADDITIONAL_RESULT_URI", uriFromFile2);
        intent.putExtra("ru.ok.tamtam.extra.CROP_STATE", jw3Var);
        intent.putExtra("ru.ok.tamtam.extra.SAVE_AS_PNG", false);
        startActivityForResult(intent, 2);
    }

    public final void s0() {
        this.j1.A();
        q0();
    }

    @Override // defpackage.r5, defpackage.the
    public final wce t() {
        if (this.s1 == null) {
            this.s1 = wf8.e0;
        }
        return this.s1;
    }

    public final void t0(int i) {
        o46 o46Var;
        int iB;
        mif mifVar = this.h1;
        Locale locale = Locale.getDefault();
        Integer numValueOf = Integer.valueOf(i + 1);
        String string = getString(whc.B);
        if (hhd.f(this.b1, "SELECTED_MEDIA_ALBUM")) {
            iB = this.d1.B0.size();
        } else {
            wk7 wk7VarL0 = l0();
            String str = this.b1;
            wk7VarL0.getClass();
            iB = hhd.f(str, "SELECTED_MEDIA_ALBUM") ? wk7VarL0.f.b() : (str == null || (o46Var = (o46) wk7VarL0.g.get(str)) == null) ? 0 : o46Var.b;
        }
        mifVar.l(String.format(locale, "%d %s %d", numValueOf, string, Integer.valueOf(iB)));
    }

    public final void u0(boolean z) {
        tg tgVarC = ((o2a) ((k93) this.O0.b)).c();
        mif mifVar = this.h1;
        boolean z2 = this.e1;
        Toolbar toolbar = (Toolbar) mifVar.b;
        if (toolbar != null) {
            if (z2) {
                tgVarC.j(toolbar);
            } else {
                tgVarC.g(toolbar);
            }
        }
        if (this.e1) {
            final ze9 ze9Var = (ze9) ((ge9) this.m1.b);
            zbf zbfVarA = eaf.a((View) ze9Var.c);
            final int i = 1;
            Runnable runnable = new Runnable() { // from class: ve9
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            ze9 ze9Var2 = ze9Var;
                            ze9Var2.w0.requestLayout();
                            ze9Var2.x0.requestLayout();
                            ze9Var2.Z.requestLayout();
                            ze9Var2.y0.requestLayout();
                            ze9Var2.A0.requestLayout();
                            break;
                        default:
                            ((View) ze9Var.c).setVisibility(0);
                            break;
                    }
                }
            };
            WeakReference weakReference = zbfVarA.a;
            View view = (View) weakReference.get();
            if (view != null) {
                view.animate().withStartAction(runnable);
            }
            zbfVarA.a(1.0f);
            final int i2 = 0;
            Runnable runnable2 = new Runnable() { // from class: ve9
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i2) {
                        case 0:
                            ze9 ze9Var2 = ze9Var;
                            ze9Var2.w0.requestLayout();
                            ze9Var2.x0.requestLayout();
                            ze9Var2.Z.requestLayout();
                            ze9Var2.y0.requestLayout();
                            ze9Var2.A0.requestLayout();
                            break;
                        default:
                            ((View) ze9Var.c).setVisibility(0);
                            break;
                    }
                }
            };
            View view2 = (View) weakReference.get();
            if (view2 != null) {
                view2.animate().withEndAction(runnable2);
            }
            zbfVarA.c(ze9Var.o.a.b());
            View view3 = (View) weakReference.get();
            if (view3 != null) {
                view3.animate().start();
            }
        } else {
            ze9 ze9Var2 = (ze9) ((ge9) this.m1.b);
            ze9Var2.B((View) ze9Var2.c, false);
        }
        if (this.c1.a) {
            if (this.e1) {
                tgVarC.j(this.j1);
            } else {
                tgVarC.g(this.j1);
            }
        }
        o88 o88Var = this.d1;
        if (o88Var != null) {
            Iterator it = o88Var.D0.values().iterator();
            while (it.hasNext()) {
                FrgLocalMedia frgLocalMedia = (FrgLocalMedia) ((WeakReference) it.next()).get();
                if (frgLocalMedia != null) {
                    frgLocalMedia.u1();
                }
            }
        }
    }
}
