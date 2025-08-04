package androidx.mediarouter.app;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import defpackage.afc;
import defpackage.fc8;
import defpackage.ga8;
import defpackage.gob;
import defpackage.j33;
import defpackage.jrb;
import defpackage.ma8;
import defpackage.na8;
import defpackage.nrb;
import defpackage.nub;
import defpackage.oa8;
import defpackage.oha;
import defpackage.pa8;
import defpackage.pfa;
import defpackage.qa8;
import defpackage.qb8;
import defpackage.ra8;
import defpackage.rq0;
import defpackage.sa8;
import defpackage.tmb;
import defpackage.trb;
import defpackage.uc;
import defpackage.vp6;
import defpackage.xb8;
import defpackage.yb8;
import defpackage.ylb;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class d extends uc {
    public static final int D1 = (int) TimeUnit.SECONDS.toMillis(30);
    public int A0;
    public final Interpolator A1;
    public Button B0;
    public final AccessibilityManager B1;
    public Button C0;
    public final vp6 C1;
    public ImageButton D0;
    public MediaRouteExpandCollapseButton E0;
    public FrameLayout F0;
    public LinearLayout G0;
    public FrameLayout H0;
    public ImageView I0;
    public TextView J0;
    public TextView K0;
    public TextView L0;
    public final boolean M0;
    public final boolean N0;
    public LinearLayout O0;
    public RelativeLayout P0;
    public LinearLayout Q0;
    public View R0;
    public OverlayListView S0;
    public c T0;
    public ArrayList U0;
    public HashSet V0;
    public HashSet W0;
    public HashSet X0;
    public SeekBar Y0;
    public final yb8 Z;
    public rq0 Z0;
    public xb8 a1;
    public int b1;
    public int c1;
    public int d1;
    public final int e1;
    public HashMap f1;
    public MediaControllerCompat g1;
    public final sa8 h1;
    public PlaybackStateCompat i1;
    public MediaDescriptionCompat j1;
    public ra8 k1;
    public Bitmap l1;
    public Uri m1;
    public boolean n1;
    public Bitmap o1;
    public int p1;
    public boolean q1;
    public boolean r1;
    public boolean s1;
    public boolean t1;
    public boolean u1;
    public int v1;
    public final ga8 w0;
    public int w1;
    public final xb8 x0;
    public int x1;
    public final Context y0;
    public Interpolator y1;
    public boolean z0;
    public final Interpolator z1;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(Context context) {
        boolean z = true;
        ContextThemeWrapper contextThemeWrapperA = fc8.a(context, true);
        super(contextThemeWrapperA, fc8.b(contextThemeWrapperA));
        this.M0 = true;
        this.C1 = new vp6(11, this);
        Context context2 = getContext();
        this.y0 = context2;
        this.h1 = new sa8(this);
        this.Z = yb8.d(context2);
        if (yb8.d == null) {
            z = false;
        } else {
            yb8.c().getClass();
        }
        this.N0 = z;
        this.w0 = new ga8(this, 2);
        yb8.b();
        this.x0 = yb8.c().f();
        p();
        this.e1 = context2.getResources().getDimensionPixelSize(tmb.mr_controller_volume_group_list_padding_top);
        this.B1 = (AccessibilityManager) context2.getSystemService("accessibility");
        this.z1 = AnimationUtils.loadInterpolator(contextThemeWrapperA, nrb.mr_linear_out_slow_in);
        this.A1 = AnimationUtils.loadInterpolator(contextThemeWrapperA, nrb.mr_fast_out_slow_in);
        new AccelerateDecelerateInterpolator();
    }

    public static void o(View view, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    public final void h(View view, int i) {
        pa8 pa8Var = new pa8(view, view.getLayoutParams().height, i, 0);
        pa8Var.setDuration(this.v1);
        pa8Var.setInterpolator(this.y1);
        view.startAnimation(pa8Var);
    }

    public final boolean i() {
        return (this.j1 == null && this.i1 == null) ? false : true;
    }

    public final void j(boolean z) {
        HashSet hashSet;
        int firstVisiblePosition = this.S0.getFirstVisiblePosition();
        for (int i = 0; i < this.S0.getChildCount(); i++) {
            View childAt = this.S0.getChildAt(i);
            xb8 xb8Var = (xb8) this.T0.getItem(firstVisiblePosition + i);
            if (!z || (hashSet = this.V0) == null || !hashSet.contains(xb8Var)) {
                ((LinearLayout) childAt.findViewById(gob.volume_item_container)).setVisibility(0);
                AnimationSet animationSet = new AnimationSet(true);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
                alphaAnimation.setDuration(0L);
                animationSet.addAnimation(alphaAnimation);
                new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f).setDuration(0L);
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
            }
        }
        Iterator it = this.S0.a.iterator();
        while (it.hasNext()) {
            oha ohaVar = (oha) it.next();
            ohaVar.k = true;
            ohaVar.l = true;
            afc afcVar = ohaVar.m;
            if (afcVar != null) {
                d dVar = (d) afcVar.b;
                dVar.X0.remove((xb8) afcVar.a);
                dVar.T0.notifyDataSetChanged();
            }
        }
        if (z) {
            return;
        }
        k(false);
    }

    public final void k(boolean z) {
        this.V0 = null;
        this.W0 = null;
        this.t1 = false;
        if (this.u1) {
            this.u1 = false;
            t(z);
        }
        this.S0.setEnabled(true);
    }

    public final int l(int i, int i2) {
        float f;
        float f2;
        if (i >= i2) {
            f = this.A0 * i2;
            f2 = i;
        } else {
            f = this.A0 * 9.0f;
            f2 = 16.0f;
        }
        return (int) ((f / f2) + 0.5f);
    }

    public final int m(boolean z) {
        if (!z && this.Q0.getVisibility() != 0) {
            return 0;
        }
        int paddingBottom = this.O0.getPaddingBottom() + this.O0.getPaddingTop();
        if (z) {
            paddingBottom += this.P0.getMeasuredHeight();
        }
        int measuredHeight = this.Q0.getVisibility() == 0 ? this.Q0.getMeasuredHeight() + paddingBottom : paddingBottom;
        return (z && this.Q0.getVisibility() == 0) ? this.R0.getMeasuredHeight() + measuredHeight : measuredHeight;
    }

    public final boolean n() {
        xb8 xb8Var = this.x0;
        return xb8Var.e() && Collections.unmodifiableList(xb8Var.u).size() > 1;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Z.a(qb8.c, this.w0, 2);
        boolean z = yb8.c;
        p();
    }

    @Override // defpackage.uc, defpackage.fn, defpackage.g83, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(R.color.transparent);
        setContentView(trb.mr_controller_material_dialog_b);
        findViewById(R.id.button3).setVisibility(8);
        qa8 qa8Var = new qa8(this);
        FrameLayout frameLayout = (FrameLayout) findViewById(gob.mr_expandable_area);
        this.F0 = frameLayout;
        frameLayout.setOnClickListener(new ma8(this, 0));
        LinearLayout linearLayout = (LinearLayout) findViewById(gob.mr_dialog_area);
        this.G0 = linearLayout;
        linearLayout.setOnClickListener(new na8());
        int i = ylb.colorPrimary;
        Context context = this.y0;
        int iG = fc8.g(context, i);
        if (j33.c(iG, fc8.g(context, R.attr.colorBackground)) < 3.0d) {
            iG = fc8.g(context, ylb.colorAccent);
        }
        Button button = (Button) findViewById(R.id.button2);
        this.B0 = button;
        button.setText(nub.mr_controller_disconnect);
        this.B0.setTextColor(iG);
        this.B0.setOnClickListener(qa8Var);
        Button button2 = (Button) findViewById(R.id.button1);
        this.C0 = button2;
        button2.setText(nub.mr_controller_stop_casting);
        this.C0.setTextColor(iG);
        this.C0.setOnClickListener(qa8Var);
        this.L0 = (TextView) findViewById(gob.mr_name);
        ((ImageButton) findViewById(gob.mr_close)).setOnClickListener(qa8Var);
        this.H0 = (FrameLayout) findViewById(gob.mr_default_control);
        ma8 ma8Var = new ma8(this, 1);
        ImageView imageView = (ImageView) findViewById(gob.mr_art);
        this.I0 = imageView;
        imageView.setOnClickListener(ma8Var);
        findViewById(gob.mr_control_title_container).setOnClickListener(ma8Var);
        this.O0 = (LinearLayout) findViewById(gob.mr_media_main_control);
        this.R0 = findViewById(gob.mr_control_divider);
        this.P0 = (RelativeLayout) findViewById(gob.mr_playback_control);
        this.J0 = (TextView) findViewById(gob.mr_control_title);
        this.K0 = (TextView) findViewById(gob.mr_control_subtitle);
        ImageButton imageButton = (ImageButton) findViewById(gob.mr_control_playback_ctrl);
        this.D0 = imageButton;
        imageButton.setOnClickListener(qa8Var);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(gob.mr_volume_control);
        this.Q0 = linearLayout2;
        linearLayout2.setVisibility(8);
        SeekBar seekBar = (SeekBar) findViewById(gob.mr_volume_slider);
        this.Y0 = seekBar;
        xb8 xb8Var = this.x0;
        seekBar.setTag(xb8Var);
        rq0 rq0Var = new rq0(this);
        this.Z0 = rq0Var;
        this.Y0.setOnSeekBarChangeListener(rq0Var);
        this.S0 = (OverlayListView) findViewById(gob.mr_volume_group_list);
        this.U0 = new ArrayList();
        c cVar = new c(this, this.S0.getContext(), this.U0);
        this.T0 = cVar;
        this.S0.setAdapter((ListAdapter) cVar);
        this.X0 = new HashSet();
        LinearLayout linearLayout3 = this.O0;
        OverlayListView overlayListView = this.S0;
        boolean zN = n();
        int iG2 = fc8.g(context, ylb.colorPrimary);
        int iG3 = fc8.g(context, ylb.colorPrimaryDark);
        if (zN && fc8.c(context) == -570425344) {
            iG3 = iG2;
            iG2 = -1;
        }
        linearLayout3.setBackgroundColor(iG2);
        overlayListView.setBackgroundColor(iG3);
        linearLayout3.setTag(Integer.valueOf(iG2));
        overlayListView.setTag(Integer.valueOf(iG3));
        MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) this.Y0;
        LinearLayout linearLayout4 = this.O0;
        int iC = fc8.c(context);
        if (Color.alpha(iC) != 255) {
            iC = j33.f(iC, ((Integer) linearLayout4.getTag()).intValue());
        }
        mediaRouteVolumeSlider.a(iC, iC);
        HashMap map = new HashMap();
        this.f1 = map;
        map.put(xb8Var, this.Y0);
        MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) findViewById(gob.mr_group_expand_collapse);
        this.E0 = mediaRouteExpandCollapseButton;
        mediaRouteExpandCollapseButton.A0 = new ma8(this, 2);
        this.y1 = this.s1 ? this.z1 : this.A1;
        this.v1 = context.getResources().getInteger(jrb.mr_controller_volume_group_list_animation_duration_ms);
        this.w1 = context.getResources().getInteger(jrb.mr_controller_volume_group_list_fade_in_duration_ms);
        this.x1 = context.getResources().getInteger(jrb.mr_controller_volume_group_list_fade_out_duration_ms);
        this.z0 = true;
        s();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.Z.f(this.w0);
        p();
        super.onDetachedFromWindow();
    }

    @Override // defpackage.uc, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 25 && i != 24) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.N0 || !this.s1) {
            this.x0.k(i == 25 ? -1 : 1);
        }
        return true;
    }

    @Override // defpackage.uc, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 25 || i == 24) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    public final void p() {
        MediaControllerCompat mediaControllerCompat = this.g1;
        sa8 sa8Var = this.h1;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.unregisterCallback(sa8Var);
            this.g1 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(boolean r13) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.mediarouter.app.d.q(boolean):void");
    }

    public final void r() {
        MediaDescriptionCompat mediaDescriptionCompat = this.j1;
        Bitmap iconBitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.getIconBitmap();
        MediaDescriptionCompat mediaDescriptionCompat2 = this.j1;
        Uri iconUri = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.getIconUri() : null;
        ra8 ra8Var = this.k1;
        Bitmap bitmap = ra8Var == null ? this.l1 : ra8Var.a;
        Uri uri = ra8Var == null ? this.m1 : ra8Var.b;
        if (bitmap == iconBitmap) {
            if (bitmap != null) {
                return;
            }
            if (uri != null && uri.equals(iconUri)) {
                return;
            }
            if (uri == null && iconUri == null) {
                return;
            }
        }
        if (!n() || this.N0) {
            ra8 ra8Var2 = this.k1;
            if (ra8Var2 != null) {
                ra8Var2.cancel(true);
            }
            ra8 ra8Var3 = new ra8(this);
            this.k1 = ra8Var3;
            ra8Var3.execute(new Void[0]);
        }
    }

    public final void s() {
        Context context = this.y0;
        int iP = pfa.p(context);
        getWindow().setLayout(iP, -2);
        View decorView = getWindow().getDecorView();
        this.A0 = (iP - decorView.getPaddingLeft()) - decorView.getPaddingRight();
        Resources resources = context.getResources();
        this.b1 = resources.getDimensionPixelSize(tmb.mr_controller_volume_group_list_item_icon_size);
        this.c1 = resources.getDimensionPixelSize(tmb.mr_controller_volume_group_list_item_height);
        this.d1 = resources.getDimensionPixelSize(tmb.mr_controller_volume_group_list_max_height);
        this.l1 = null;
        this.m1 = null;
        r();
        q(false);
    }

    public final void t(boolean z) {
        this.H0.requestLayout();
        this.H0.getViewTreeObserver().addOnGlobalLayoutListener(new oa8(this, z));
    }

    public final void u(boolean z) {
        int i = 0;
        this.R0.setVisibility((this.Q0.getVisibility() == 0 && z) ? 0 : 8);
        LinearLayout linearLayout = this.O0;
        if (this.Q0.getVisibility() == 8 && !z) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }
}
