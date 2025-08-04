package ru.ok.messages.media.attaches;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.a;
import androidx.viewpager.widget.ViewPager;
import defpackage.a06;
import defpackage.a1e;
import defpackage.ad2;
import defpackage.al7;
import defpackage.at7;
import defpackage.b;
import defpackage.bd;
import defpackage.bd2;
import defpackage.bk4;
import defpackage.ci9;
import defpackage.cic;
import defpackage.cnc;
import defpackage.d5;
import defpackage.de;
import defpackage.dh4;
import defpackage.e5;
import defpackage.eaf;
import defpackage.ete;
import defpackage.f10;
import defpackage.f5;
import defpackage.fd9;
import defpackage.h5;
import defpackage.hd0;
import defpackage.i5;
import defpackage.im;
import defpackage.in4;
import defpackage.j10;
import defpackage.j5;
import defpackage.jj7;
import defpackage.jlc;
import defpackage.js;
import defpackage.k5;
import defpackage.k93;
import defpackage.kg8;
import defpackage.kjd;
import defpackage.l03;
import defpackage.l89;
import defpackage.mg;
import defpackage.mif;
import defpackage.mn;
import defpackage.nn4;
import defpackage.nqc;
import defpackage.nr8;
import defpackage.o10;
import defpackage.o2a;
import defpackage.og0;
import defpackage.pn1;
import defpackage.pv0;
import defpackage.q98;
import defpackage.r98;
import defpackage.r9f;
import defpackage.s5;
import defpackage.s98;
import defpackage.sk7;
import defpackage.t98;
import defpackage.t9f;
import defpackage.tg;
import defpackage.udd;
import defpackage.v06;
import defpackage.v10;
import defpackage.vo8;
import defpackage.vx5;
import defpackage.wce;
import defpackage.wf8;
import defpackage.xm8;
import defpackage.yia;
import defpackage.yle;
import defpackage.yqb;
import defpackage.z40;
import defpackage.zg4;
import defpackage.zhc;
import defpackage.zrb;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import ru.ok.messages.media.attaches.fragments.FrgAttachPhoto;
import ru.ok.messages.media.attaches.fragments.FrgAttachVideo;
import ru.ok.messages.media.attaches.fragments.FrgAttachView;
import ru.ok.messages.media.chat.FrgChatMediaLoader;
import ru.ok.messages.messages.widgets.Chronometer;
import ru.ok.messages.secret.widgets.TimerView;

/* loaded from: classes2.dex */
public class ActAttachesView extends s5 implements v06, ad2, yle, r98 {
    public static final HashSet D1 = new HashSet(Arrays.asList(j10.c, j10.o));
    public q98 A1;
    public bd B1;
    public wf8 C1;
    public v10 a1;
    public View b1;
    public TextView c1;
    public TextView d1;
    public ImageButton e1;
    public ViewPager j1;
    public String k1;
    public String l1;
    public FrgChatMediaLoader m1;
    public View n1;
    public TextView o1;
    public RelativeLayout p1;
    public og0 q1;
    public FrameLayout r1;
    public TimerView s1;
    public Chronometer t1;
    public mif u1;
    public int v1;
    public View w1;
    public View x1;
    public tg y1;
    public q98 z1;
    public final ArrayList Z0 = new ArrayList();
    public boolean f1 = false;
    public boolean g1 = false;
    public boolean h1 = false;
    public boolean i1 = false;

    @Override // defpackage.r5, androidx.fragment.app.b
    public final void U() {
        super.U();
        if (this.g1) {
            a aVarD = P().D(yqb.act_attachments_view__fl_transition);
            nr8 nr8Var = (nr8) getIntent().getParcelableExtra("ru.ok.tamtam.extra.START_MESSAGE");
            j0(aVarD, nr8Var != null ? nr8Var.a : null);
        }
    }

    @Override // defpackage.r5
    public final String Z() {
        return "MEDIA_VIEWER";
    }

    @Override // defpackage.yle
    public final mif a() {
        return this.u1;
    }

    @Override // defpackage.r98
    public final q98 b() {
        if (this.z1 == null) {
            s98 s98VarK = ((o2a) ((k93) this.O0.b)).k();
            getIntent().getBooleanExtra("ru.ok.tamtam.extra.CAST_ENABLED", true);
            this.z1 = s98VarK.m(t98.c, new z40(true, false, true));
        }
        return this.z1;
    }

    @Override // defpackage.i16
    public final void c(boolean z, boolean z2, boolean z3) {
        this.f1 = z;
        if (z) {
            g0(null);
        } else {
            b0(null);
        }
        s0(z2, z3);
    }

    @Override // defpackage.r5
    public final void c0(int i, int i2, Intent intent) {
        og0 og0Var = this.q1;
        if (i == og0Var.b) {
            og0Var.getClass();
        }
    }

    @Override // defpackage.i16
    public final void e() {
        boolean z = !this.f1;
        this.f1 = z;
        c(z, true, false);
    }

    @Override // defpackage.i16
    public final boolean f() {
        return this.f1;
    }

    @Override // defpackage.r98
    public final q98 i() {
        if (this.A1 == null) {
            this.A1 = ((o2a) ((k93) this.O0.b)).k().m(t98.a, new z40(false, true, true));
        }
        return this.A1;
    }

    public final void j0(a aVar, xm8 xm8Var) {
        udd.q("ru.ok.messages.media.attaches.ActAttachesView", "endTransition: start");
        if (isFinishing() || !this.T0) {
            this.g1 = true;
            return;
        }
        findViewById(yqb.act_attachments_view__fl_transition).setVisibility(8);
        if (aVar != null) {
            vx5 vx5VarP = P();
            vx5VarP.getClass();
            hd0 hd0Var = new hd0(vx5VarP);
            hd0Var.h(aVar);
            hd0Var.d(false);
        }
        udd.q("ru.ok.messages.media.attaches.ActAttachesView", "endTransition: setPagerVisibility");
        this.j1.setVisibility(0);
        FrgChatMediaLoader frgChatMediaLoader = this.m1;
        if (frgChatMediaLoader != null) {
            ArrayList arrayList = frgChatMediaLoader.F1.d;
            if (arrayList.size() > 0) {
                l0(arrayList);
            } else {
                l0(Collections.singletonList(xm8Var));
            }
        }
        s0(true, false);
    }

    public final long k0() {
        return getIntent().getLongExtra("ru.ok.tamtam.extra.CHAT_ID", 0L);
    }

    public final void l0(List list) throws Resources.NotFoundException {
        udd.n("ru.ok.messages.media.attaches.ActAttachesView", "onLoadInitial: count=" + list.size());
        if (this.j1.getVisibility() != 0) {
            return;
        }
        o0(list);
    }

    public final void m0(xm8 xm8Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Z0;
            if (i >= arrayList.size()) {
                break;
            }
            if (((xm8) arrayList.get(i)).a.b == xm8Var.a.b) {
                arrayList.set(i, xm8Var);
                break;
            }
            i++;
        }
        q0();
    }

    public final void n0() {
        if (this.z1 != null) {
            ((o2a) ((k93) this.O0.b)).k().r(this.z1);
            this.z1 = null;
        }
        if (this.A1 != null) {
            ((o2a) ((k93) this.O0.b)).k().r(this.A1);
            this.A1 = null;
        }
    }

    public final void o0(List list) throws Resources.NotFoundException {
        if (!getIntent().getBooleanExtra("ru.ok.tamtam.extra.SINGLE_ATTACH", false)) {
            list = FrgChatMediaLoader.s1(list, D1);
        }
        if (this.a1 == null) {
            v10 v10Var = new v10(P(), this.Z0, this, getIntent().getBooleanExtra("ru.ok.tamtam.extra.START_WITH_LOW_RES", false), getIntent().getBooleanExtra("ru.ok.tamtam.extra.COMPAT_MODE", false));
            this.a1 = v10Var;
            String str = this.l1;
            if (str != null) {
                v10Var.q = str;
                this.l1 = null;
            }
            this.j1.setAdapter(v10Var);
        }
        if (getIntent().getBooleanExtra("ru.ok.tamtam.extra.EXTRA_WITH_TRANSITION", false) || getIntent().getBooleanExtra("ru.ok.tamtam.extra.SINGLE_ATTACH", false) || getIntent().getBooleanExtra("ru.ok.tamtam.extra.START_COMPAT_VIDEO", false)) {
            this.a1.p = this.k1;
        }
        v10 v10Var2 = this.a1;
        v10Var2.k.clear();
        v10Var2.j.clear();
        this.a1.j(list, true);
        this.a1.d();
        v10 v10Var3 = this.a1;
        if (v10Var3 != null) {
            int iIndexOf = v10Var3.j.indexOf(this.k1);
            if (iIndexOf != -1) {
                ViewPager viewPager = this.j1;
                viewPager.N0 = false;
                viewPager.v(iIndexOf, 0, false, false);
                q0();
            }
        }
    }

    @Override // defpackage.r5, defpackage.e83, android.app.Activity
    public final void onBackPressed() {
        n0();
        super.onBackPressed();
    }

    @Override // defpackage.im, defpackage.e83, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) throws IllegalAccessException, NoSuchMethodException, Resources.NotFoundException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Toolbar toolbar;
        super.onConfigurationChanged(configuration);
        int i = this.v1;
        int i2 = configuration.orientation;
        if (i != i2) {
            this.B1.d(i2, "ATTACHES_SCREEN_ORIENTATION_CHANGED");
        }
        this.v1 = configuration.orientation;
        this.h1 = true;
        mif mifVar = this.u1;
        if (mifVar != null && (toolbar = (Toolbar) mifVar.b) != null) {
            mn mnVar = (mn) mifVar.a;
            if (mnVar.M() != null) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = dh4.a(mnVar.M());
                toolbar.setLayoutParams(layoutParams);
            }
        }
        ViewGroup.LayoutParams layoutParams2 = this.p1.getLayoutParams();
        layoutParams2.height = dh4.a(this);
        this.p1.setLayoutParams(layoutParams2);
        v10 v10Var = this.a1;
        if (v10Var != null) {
            int iIndexOf = v10Var.j.indexOf(this.k1);
            if (iIndexOf != -1) {
                ViewPager viewPager = this.j1;
                viewPager.N0 = false;
                viewPager.v(iIndexOf, 0, false, false);
                q0();
            }
        }
        at7.Q(new b(2, this), 300L);
        r0();
    }

    @Override // defpackage.r5, androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, Resources.NotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        FrgAttachView frgAttachVideo;
        TransitionSet transitionSetB;
        boolean z;
        int i = 0;
        super.onCreate(bundle);
        getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        this.z1 = b();
        this.A1 = i();
        if (bundle != null) {
            al7 al7Var = (al7) this.z1;
            al7Var.h = bundle.getFloat(al7Var.b("MediaPlayerController.Volume"));
            al7Var.i = bundle.getBoolean(al7Var.b("MediaPlayerController.Looping"));
            al7Var.j = bundle.getBoolean(al7Var.b("MediaPlayerController.PlayWhenReady"));
            al7 al7Var2 = (al7) this.A1;
            al7Var2.h = bundle.getFloat(al7Var2.b("MediaPlayerController.Volume"));
            al7Var2.i = bundle.getBoolean(al7Var2.b("MediaPlayerController.Looping"));
            al7Var2.j = bundle.getBoolean(al7Var2.b("MediaPlayerController.PlayWhenReady"));
        }
        this.y1 = ((o2a) ((k93) this.O0.b)).c();
        this.B1 = ((o2a) ((k93) this.O0.b)).b();
        this.v1 = getResources().getConfiguration().orientation;
        this.u1 = i0(zrb.act_attachments_view);
        findViewById(yqb.act_attachments_view__fl_root);
        ci9 ci9Var = new ci9(new mn((im) this), (Toolbar) findViewById(yqb.toolbar));
        ci9Var.c = t();
        mif mifVar = new mif(ci9Var);
        this.u1 = mifVar;
        d5 d5Var = new d5(i, this);
        Toolbar toolbar = (Toolbar) mifVar.b;
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(d5Var);
        }
        mif mifVar2 = this.u1;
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
        mif mifVar3 = this.u1;
        int i4 = ((zg4) this.O0.c).a;
        Toolbar toolbar3 = (Toolbar) mifVar3.b;
        if (toolbar3 != null) {
            WeakHashMap weakHashMap = eaf.a;
            t9f.s(toolbar3, i4);
        }
        ViewPager viewPager = (ViewPager) findViewById(yqb.act_attachments_view__vp_pager);
        this.j1 = viewPager;
        viewPager.b(new j5(this, i));
        this.b1 = findViewById(yqb.act_attachments_view__rl_info);
        this.x1 = findViewById(yqb.act_attachments_view__info_separator);
        this.p1 = (RelativeLayout) this.b1.findViewById(yqb.act_attachments_view__rl_author);
        this.c1 = (TextView) findViewById(yqb.act_attachments_view__tv_author);
        this.d1 = (TextView) findViewById(yqb.act_attachments_view__tv_date);
        ImageButton imageButton = (ImageButton) findViewById(yqb.act_attachments_view__iv_forward);
        this.e1 = imageButton;
        at7.i(imageButton, new f5(i, this));
        this.n1 = findViewById(yqb.act_attachments_view__fl_caption);
        this.o1 = (TextView) findViewById(yqb.act_attachments_view__tv_caption);
        this.w1 = findViewById(yqb.act_attachments_view__caption_divider);
        this.r1 = (FrameLayout) findViewById(yqb.act_attachments_view__fl_timer);
        this.s1 = (TimerView) findViewById(yqb.act_attachments_view__timer);
        this.t1 = (Chronometer) findViewById(yqb.act_attachments_view__chrono);
        this.b1.setBackgroundColor(this.C1.m);
        this.e1.setColorFilter(this.C1.w);
        this.e1.setBackground(this.C1.a());
        int i5 = this.C1.F;
        this.o1.setTextColor(i5);
        this.w1.setBackgroundColor(this.C1.K);
        this.c1.setTextColor(i5);
        this.d1.setTextColor(i5);
        mif mifVar4 = this.u1;
        wf8 wf8Var = this.C1;
        mifVar4.c = wf8Var;
        js.b(wf8Var, ((Toolbar) mifVar4.b).getMenu(), null);
        js.d(wf8Var, (Toolbar) mifVar4.b, (TextView) mifVar4.o, (TextView) mifVar4.X, wf8Var.F, wf8Var.M);
        f0(t().L);
        this.x1.setBackgroundColor(this.C1.K);
        View view = this.b1;
        e5 e5Var = new e5(this);
        WeakHashMap weakHashMap2 = eaf.a;
        t9f.u(view, e5Var);
        r9f.c(this.b1);
        nr8 nr8Var = (nr8) getIntent().getParcelableExtra("ru.ok.tamtam.extra.START_MESSAGE");
        xm8 xm8Var = nr8Var != null ? nr8Var.a : null;
        if (xm8Var == null) {
            finish();
            return;
        }
        long jK0 = k0();
        boolean booleanExtra = getIntent().getBooleanExtra("ru.ok.tamtam.extra.SINGLE_ATTACH", false);
        vo8 vo8Var = xm8Var.a;
        if (!booleanExtra) {
            FrgChatMediaLoader frgChatMediaLoader = (FrgChatMediaLoader) P().E("photo_video");
            this.m1 = frgChatMediaLoader;
            if (frgChatMediaLoader == null) {
                long j = vo8Var.b;
                Long lValueOf = Long.valueOf(j);
                HashSet hashSet = kg8.d;
                boolean booleanExtra2 = getIntent().getBooleanExtra("ru.ok.tamtam.extra.DESC_ORDER", false);
                udd.p("ru.ok.messages.media.chat.FrgChatMediaLoader", "newInstance: chatId = %d, initialMessageId = %d, descOrder = %b", Long.valueOf(jK0), lValueOf, Boolean.valueOf(booleanExtra2));
                FrgChatMediaLoader frgChatMediaLoader2 = new FrgChatMediaLoader();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("ru.ok.tamtam.extra.CHAT_ID", jK0);
                bundle2.putBoolean("ru.ok.tamtam.extra.DESC_ORDER", booleanExtra2);
                bundle2.putIntegerArrayList("ru.ok.tamtam.extra.TYPES", new ArrayList<>(hashSet));
                bundle2.putLong("ru.ok.tamtam.extra.INITIAL_MESSAGE_ID", j);
                frgChatMediaLoader2.Y0(bundle2);
                this.m1 = frgChatMediaLoader2;
                vx5 vx5VarP = P();
                FrgChatMediaLoader frgChatMediaLoader3 = this.m1;
                vx5VarP.getClass();
                hd0 hd0Var = new hd0(vx5VarP);
                hd0Var.f(0, frgChatMediaLoader3, "photo_video", 1);
                hd0Var.d(false);
            }
        }
        if (bundle == null) {
            udd.q("ru.ok.messages.media.attaches.ActAttachesView", "onCreate: savedInstanceState == null");
            this.k1 = getIntent().getStringExtra("ru.ok.tamtam.extra.START_LOCAL_ID");
            this.l1 = getIntent().getStringExtra("ru.ok.tamtam.extra.PLAY_VIDEO_ID");
            if (getIntent().getBooleanExtra("ru.ok.tamtam.extra.EXTRA_WITH_TRANSITION", false)) {
                jj7 jj7Var = vo8Var.D0;
                o10 o10VarU = null;
                for (int i6 = 0; i6 < jj7Var.v(); i6++) {
                    if (jj7Var.u(i6).q.equals(getIntent().getStringExtra("ru.ok.tamtam.extra.START_LOCAL_ID"))) {
                        o10VarU = jj7Var.u(i6);
                    }
                }
                if (o10VarU == null) {
                    o10VarU = jj7Var.u(0);
                }
                if (o10VarU.g()) {
                    f10 f10Var = o10VarU.g;
                    if (f10Var.a()) {
                        o10VarU = f10Var.g;
                    }
                }
                boolean zJ = ete.J(o10VarU);
                boolean zF = o10VarU.f();
                if (zF || zJ) {
                    Bundle bundleT1 = FrgAttachView.t1(o10VarU, xm8Var, true, false, getIntent().getBooleanExtra("ru.ok.tamtam.extra.START_WITH_LOW_RES", false));
                    FrgAttachPhoto frgAttachPhoto = new FrgAttachPhoto();
                    frgAttachPhoto.Y0(bundleT1);
                    frgAttachVideo = frgAttachPhoto;
                } else {
                    Bundle bundleT12 = FrgAttachView.t1(o10VarU, xm8Var, true, false, false);
                    bundleT12.putBoolean("ru.ok.tamtam.extra.PLAY_AT_START", false);
                    frgAttachVideo = new FrgAttachVideo();
                    frgAttachVideo.Y0(bundleT12);
                }
                frgAttachVideo.Z.putBoolean("ru.ok.tamtam.extra.COMPAT_MODE", getIntent().getBooleanExtra("ru.ok.tamtam.extra.COMPAT_MODE", false));
                kjd.c(P(), yqb.act_attachments_view__fl_transition, frgAttachVideo, "ru.ok.messages.media.attaches.fragments.FrgAttachPhoto");
                this.j1.setVisibility(8);
                this.b1.setVisibility(8);
                Toolbar toolbar4 = (Toolbar) this.u1.b;
                if (toolbar4 != null) {
                    toolbar4.setVisibility(8);
                }
                Rect rect = (Rect) getIntent().getParcelableExtra("ru.ok.tamtam.extra.EXTRA_TRANSITION_RECT");
                jlc jlcVar = jlc.j;
                jlc jlcVar2 = jlc.g;
                if (zF || zJ) {
                    transitionSetB = nn4.b(jlcVar2, o10VarU.i() ? jlcVar2 : jlcVar);
                } else {
                    transitionSetB = new TransitionSet();
                    transitionSetB.addTransition(new ChangeBounds());
                }
                if (rect != null) {
                    z = true;
                    transitionSetB.addTransition(new l03(rect, true));
                } else {
                    z = true;
                }
                if (!zF || TextUtils.isEmpty(o10VarU.b.x0)) {
                    z = false;
                }
                float[] floatArrayExtra = getIntent().getFloatArrayExtra("ru.ok.tamtam.extra.EXTRA_TRANSITION_CORNERS");
                if (floatArrayExtra != null && !z) {
                    transitionSetB.addTransition(new in4(floatArrayExtra, in4.o));
                }
                transitionSetB.addListener((Transition.TransitionListener) new h5(this, frgAttachVideo, xm8Var));
                setEnterSharedElementCallback(new i5(rect));
                transitionSetB.setDuration(200L);
                getWindow().setSharedElementEnterTransition(transitionSetB);
                if (vo8Var.C()) {
                    jlcVar = jlcVar2;
                }
                TransitionSet transitionSetB2 = nn4.b(jlcVar, jlcVar2);
                Rect rect2 = (Rect) getIntent().getParcelableExtra("ru.ok.tamtam.extra.EXTRA_TRANSITION_RECT");
                if (rect2 != null) {
                    transitionSetB2.addTransition(new l03(rect2, false));
                }
                float[] floatArrayExtra2 = getIntent().getFloatArrayExtra("ru.ok.tamtam.extra.EXTRA_TRANSITION_CORNERS");
                if (floatArrayExtra2 != null) {
                    transitionSetB2.addTransition(new in4(in4.o, floatArrayExtra2));
                }
                transitionSetB2.setDuration(200L);
                getWindow().setSharedElementReturnTransition(transitionSetB2);
            }
        } else {
            this.k1 = bundle.getString("ru.ok.tamtam.extra.START_LOCAL_ID");
            this.f1 = bundle.getBoolean("ru.ok.tamtam.extra.UI_STATE");
            this.g1 = bundle.getBoolean("ru.ok.tamtam.extra.EXTRA_FINISH_TRANSITION_ON_RESUME");
            s0(false, false);
        }
        if (this.m1 == null) {
            o0(Collections.singletonList(xm8Var));
            p0(0);
            ((o2a) ((k93) this.O0.b)).getClass();
            sk7 sk7VarM = nqc.a.m();
            long j2 = vo8Var.b;
            sk7VarM.getClass();
            sk7.b(sk7VarM, j2, false, 2).m(cnc.b()).i(de.a()).k(new pn1(new e5(this), 2, new pv0(11)));
        }
        this.q1 = new og0(987);
        c(false, false, false);
    }

    @Override // defpackage.r5, defpackage.im, androidx.fragment.app.b, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        n0();
    }

    @a1e
    public void onEvent(l89 l89Var) throws Resources.NotFoundException {
        List list;
        boolean z;
        xm8 xm8Var;
        Object obj;
        if (this.T0 && l89Var.b == k0() && (list = l89Var.X) != null) {
            if (this.m1 == null) {
                for (int i = 0; i < this.a1.j.size(); i++) {
                    yia yiaVarL = this.a1.l(i);
                    if (yiaVarL != null && (obj = yiaVarL.b) != null && list.contains(Long.valueOf(((xm8) obj).a.b))) {
                        a06.H(0, this, getString(cic.x1));
                        overridePendingTransition(0, 0);
                        finish();
                        return;
                    }
                }
                return;
            }
            int currentItem = this.j1.getCurrentItem();
            Iterator it = list.iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (true) {
                z = true;
                if (!it.hasNext()) {
                    break;
                }
                Long l = (Long) it.next();
                FrgChatMediaLoader frgChatMediaLoader = this.m1;
                long jLongValue = l.longValue();
                Iterator it2 = frgChatMediaLoader.F1.d.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        xm8Var = (xm8) it2.next();
                        if (xm8Var.a.b == jLongValue) {
                            break;
                        }
                    } else {
                        xm8Var = null;
                        break;
                    }
                }
                if (xm8Var != null) {
                    if (xm8Var.a.c == 0) {
                        z2 = true;
                        z3 = true;
                    } else {
                        z2 = true;
                    }
                }
                FrgChatMediaLoader frgChatMediaLoader2 = this.m1;
                long jLongValue2 = l.longValue();
                bd2 bd2Var = frgChatMediaLoader2.F1;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = bd2Var.d;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((xm8) arrayList.get(i2)).a.b == jLongValue2) {
                        arrayList.remove(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (z2) {
                if (this.m1.F1.d.size() > 0) {
                    o0(this.m1.F1.d);
                    if (currentItem >= this.a1.j.size()) {
                        currentItem = this.a1.j.size() - 1;
                    }
                    yia yiaVarL2 = this.a1.l(currentItem);
                    if (yiaVarL2 != null) {
                        String str = ((o10) yiaVarL2.a).q;
                        boolean z4 = !TextUtils.equals(str, this.k1);
                        this.k1 = str;
                        p0(currentItem);
                        ViewPager viewPager = this.j1;
                        viewPager.N0 = false;
                        viewPager.v(currentItem, 0, false, false);
                        z = z4;
                    } else {
                        z = false;
                    }
                } else {
                    overridePendingTransition(0, 0);
                    finish();
                }
                if (z) {
                    a06.H(0, this, getString(z3 ? cic.e3 : cic.x1));
                }
            }
        }
    }

    @Override // defpackage.r5, androidx.fragment.app.b, android.app.Activity
    public final void onPause() {
        super.onPause();
        FrgChatMediaLoader frgChatMediaLoader = this.m1;
        if (frgChatMediaLoader != null) {
            frgChatMediaLoader.F1.o.remove(this);
        }
        if (this.z1 != null) {
            ((o2a) ((k93) this.O0.b)).k().n(this.z1);
        }
        if (this.A1 != null) {
            ((o2a) ((k93) this.O0.b)).k().n(this.A1);
        }
    }

    @Override // defpackage.r5, androidx.fragment.app.b, android.app.Activity
    public final void onResume() throws Resources.NotFoundException {
        super.onResume();
        FrgChatMediaLoader frgChatMediaLoader = this.m1;
        if (frgChatMediaLoader != null) {
            if (!this.h1 && frgChatMediaLoader.F1.d.size() > 0 && this.m1.F1.d.size() != this.Z0.size()) {
                l0(this.m1.F1.d);
            }
            this.h1 = false;
            this.m1.F1.o.add(this);
            if (this.m1.F1.k) {
                q0();
            }
        }
        v10 v10Var = this.a1;
        if (v10Var == null) {
            return;
        }
        if (v10Var.k.size() != 0) {
            v10 v10Var2 = this.a1;
            a aVar = (a) v10Var2.g.get(v10Var2.h(this.j1.getCurrentItem()));
            if (aVar instanceof FrgAttachVideo) {
                ((FrgAttachVideo) aVar).G1();
            }
        }
        if (this.z1 != null) {
            ((o2a) ((k93) this.O0.b)).k().k(this.z1);
        }
        if (this.A1 != null) {
            ((o2a) ((k93) this.O0.b)).k().k(this.A1);
        }
        c(this.f1, false, false);
    }

    @Override // defpackage.r5, defpackage.e83, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        yia yiaVarL;
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("ru.ok.tamtam.extra.UI_STATE", this.f1);
        v10 v10Var = this.a1;
        bundle.putString("ru.ok.tamtam.extra.START_LOCAL_ID", (v10Var == null || v10Var.k.size() == 0 || (yiaVarL = this.a1.l(this.j1.getCurrentItem())) == null) ? null : ((o10) yiaVarL.a).q);
        bundle.putBoolean("ru.ok.tamtam.extra.EXTRA_FINISH_TRANSITION_ON_RESUME", this.g1);
        q98 q98Var = this.z1;
        if (q98Var != null) {
            al7 al7Var = (al7) q98Var;
            bundle.putFloat(al7Var.b("MediaPlayerController.Volume"), al7Var.h);
            bundle.putBoolean(al7Var.b("MediaPlayerController.Looping"), al7Var.i);
            bundle.putBoolean(al7Var.b("MediaPlayerController.PlayWhenReady"), al7Var.j);
        }
        q98 q98Var2 = this.A1;
        if (q98Var2 != null) {
            al7 al7Var2 = (al7) q98Var2;
            bundle.putFloat(al7Var2.b("MediaPlayerController.Volume"), al7Var2.h);
            bundle.putBoolean(al7Var2.b("MediaPlayerController.Looping"), al7Var2.i);
            bundle.putBoolean(al7Var2.b("MediaPlayerController.PlayWhenReady"), al7Var2.j);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        v10 v10Var = this.a1;
        if (v10Var != null) {
            Iterator it = v10Var.o.values().iterator();
            while (it.hasNext()) {
                FrgAttachView frgAttachView = (FrgAttachView) ((WeakReference) it.next()).get();
                if (frgAttachView != null) {
                    frgAttachView.y1(z);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p0(int r21) {
        /*
            Method dump skipped, instructions count: 605
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.media.attaches.ActAttachesView.p0(int):void");
    }

    public final void q0() {
        v10 v10Var = this.a1;
        if (v10Var != null) {
            int iIndexOf = v10Var.j.indexOf(this.k1);
            if (iIndexOf != -1) {
                p0(iIndexOf);
            }
        }
    }

    public final void r0() {
        fd9 fd9Var;
        v10 v10Var = this.a1;
        if (v10Var == null) {
            return;
        }
        FrgAttachView frgAttachViewK = v10Var.k(this.k1);
        if (!(frgAttachViewK instanceof FrgAttachVideo) || (fd9Var = ((FrgAttachVideo) frgAttachViewK).R1) == null) {
            return;
        }
        View viewU1 = fd9Var.u1();
        viewU1.post(new mg(viewU1, 5));
    }

    public final void s0(boolean z, boolean z2) {
        if (this.f1) {
            this.y1.j((Toolbar) this.u1.b);
            this.y1.j(this.b1);
            this.y1.j(this.x1);
        } else {
            this.y1.g((Toolbar) this.u1.b);
            this.y1.g(this.b1);
            this.y1.g(this.x1);
        }
        boolean z3 = this.f1;
        if (this.r1.getVisibility() != 8) {
            if (z3) {
                if (z) {
                    this.r1.animate().alpha(1.0f).setListener(new k5(this, 0));
                } else {
                    this.r1.animate().cancel();
                    this.r1.setVisibility(0);
                    this.r1.setAlpha(1.0f);
                }
            } else if (z) {
                this.r1.animate().alpha(0.0f).setListener(new k5(this, 1));
            } else {
                this.r1.animate().cancel();
                this.r1.setVisibility(4);
                this.r1.setAlpha(0.0f);
            }
        }
        v10 v10Var = this.a1;
        if (v10Var == null) {
            return;
        }
        Iterator it = v10Var.o.values().iterator();
        while (it.hasNext()) {
            FrgAttachView frgAttachView = (FrgAttachView) ((WeakReference) it.next()).get();
            if (frgAttachView != null) {
                frgAttachView.D1();
            }
        }
    }

    @Override // defpackage.r5, defpackage.the
    public final wce t() {
        if (this.C1 == null) {
            this.C1 = wf8.e0;
        }
        return this.C1;
    }

    @a1e
    public void onEvent(bk4 bk4Var) {
        yia yiaVarL;
        v10 v10Var = this.a1;
        if (v10Var == null || !this.T0 || (yiaVarL = v10Var.l(this.j1.getCurrentItem())) == null) {
            return;
        }
        o10 o10Var = (o10) yiaVarL.a;
        if (o10Var.d != null) {
            if (o10Var.q.equals(bk4Var.o)) {
                this.c1.setText(getString(cic.g3));
                this.d1.setVisibility(8);
                this.i1 = true;
            }
        }
    }
}
