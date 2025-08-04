package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class trf extends n1g implements n6 {
    public static final AccelerateInterpolator D = new AccelerateInterpolator();
    public static final DecelerateInterpolator E = new DecelerateInterpolator();
    public final rrf A;
    public final rrf B;
    public final mv4 C;
    public Context f;
    public Context g;
    public ActionBarOverlayLayout h;
    public ActionBarContainer i;
    public t24 j;
    public ActionBarContextView k;
    public final View l;
    public boolean m;
    public srf n;
    public srf o;
    public m7 p;
    public boolean q;
    public final ArrayList r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public acf x;
    public boolean y;
    public boolean z;

    public trf(Activity activity, boolean z) {
        super(3);
        new ArrayList();
        this.r = new ArrayList();
        this.s = 0;
        this.t = true;
        this.w = true;
        this.A = new rrf(this, 0);
        this.B = new rrf(this, 1);
        this.C = new mv4(29, this);
        View decorView = activity.getWindow().getDecorView();
        h0(decorView);
        if (z) {
            return;
        }
        this.l = decorView.findViewById(R.id.content);
    }

    @Override // defpackage.n1g
    public final void H() {
        i0(this.f.getResources().getBoolean(dmb.abc_action_bar_embed_tabs));
    }

    @Override // defpackage.n1g
    public final boolean J(int i, KeyEvent keyEvent) {
        pl8 pl8Var;
        srf srfVar = this.n;
        if (srfVar == null || (pl8Var = srfVar.o) == null) {
            return false;
        }
        pl8Var.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return pl8Var.performShortcut(i, keyEvent, 0);
    }

    @Override // defpackage.n1g
    public final void V(boolean z) {
        if (this.m) {
            return;
        }
        int i = z ? 4 : 0;
        cme cmeVar = (cme) this.j;
        int i2 = cmeVar.b;
        this.m = true;
        cmeVar.a((i & 4) | (i2 & (-5)));
    }

    @Override // defpackage.n1g
    public final void W(boolean z) {
        acf acfVar;
        this.y = z;
        if (z || (acfVar = this.x) == null) {
            return;
        }
        acfVar.a();
    }

    @Override // defpackage.n1g
    public final void X(CharSequence charSequence) {
        cme cmeVar = (cme) this.j;
        if (cmeVar.g) {
            return;
        }
        cmeVar.h = charSequence;
        if ((cmeVar.b & 8) != 0) {
            Toolbar toolbar = cmeVar.a;
            toolbar.setTitle(charSequence);
            if (cmeVar.g) {
                eaf.k(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // defpackage.n1g
    public final n7 Y(b2b b2bVar) {
        srf srfVar = this.n;
        if (srfVar != null) {
            srfVar.a();
        }
        this.h.setHideOnContentScrollEnabled(false);
        this.k.e();
        srf srfVar2 = new srf(this, this.k.getContext(), b2bVar);
        pl8 pl8Var = srfVar2.o;
        pl8Var.w();
        try {
            if (!srfVar2.X.k(srfVar2, pl8Var)) {
                return null;
            }
            this.n = srfVar2;
            srfVar2.h();
            this.k.c(srfVar2);
            g0(true);
            return srfVar2;
        } finally {
            pl8Var.v();
        }
    }

    @Override // defpackage.n1g
    public final boolean e() {
        rle rleVar;
        t24 t24Var = this.j;
        if (t24Var == null || (rleVar = ((cme) t24Var).a.e1) == null || rleVar.b == null) {
            return false;
        }
        rle rleVar2 = ((cme) t24Var).a.e1;
        ul8 ul8Var = rleVar2 == null ? null : rleVar2.b;
        if (ul8Var == null) {
            return true;
        }
        ul8Var.collapseActionView();
        return true;
    }

    public final void g0(boolean z) {
        zbf zbfVarI;
        zbf zbfVarI2;
        if (z) {
            if (!this.v) {
                this.v = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.h;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                j0(false);
            }
        } else if (this.v) {
            this.v = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.h;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            j0(false);
        }
        if (!this.i.isLaidOut()) {
            if (z) {
                ((cme) this.j).a.setVisibility(4);
                this.k.setVisibility(0);
                return;
            } else {
                ((cme) this.j).a.setVisibility(0);
                this.k.setVisibility(8);
                return;
            }
        }
        if (z) {
            cme cmeVar = (cme) this.j;
            zbfVarI = eaf.a(cmeVar.a);
            zbfVarI.a(0.0f);
            zbfVarI.c(100L);
            zbfVarI.d(new bme(cmeVar, 4));
            zbfVarI2 = this.k.i(0, 200L);
        } else {
            cme cmeVar2 = (cme) this.j;
            zbf zbfVarA = eaf.a(cmeVar2.a);
            zbfVarA.a(1.0f);
            zbfVarA.c(200L);
            zbfVarA.d(new bme(cmeVar2, 0));
            zbfVarI = this.k.i(8, 100L);
            zbfVarI2 = zbfVarA;
        }
        acf acfVar = new acf();
        ArrayList arrayList = acfVar.a;
        arrayList.add(zbfVarI);
        View view = (View) zbfVarI.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) zbfVarI2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(zbfVarI2);
        acfVar.b();
    }

    public final void h0(View view) {
        t24 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(pob.decor_content_parent);
        this.h = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(pob.action_bar);
        if (callbackFindViewById instanceof t24) {
            wrapper = (t24) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.j = wrapper;
        this.k = (ActionBarContextView) view.findViewById(pob.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(pob.action_bar_container);
        this.i = actionBarContainer;
        t24 t24Var = this.j;
        if (t24Var == null || this.k == null || actionBarContainer == null) {
            throw new IllegalStateException(trf.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((cme) t24Var).a.getContext();
        this.f = context;
        if ((((cme) this.j).b & 4) != 0) {
            this.m = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.j.getClass();
        i0(context.getResources().getBoolean(dmb.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f.obtainStyledAttributes(null, nwb.ActionBar, ylb.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(nwb.ActionBar_hideOnContentScroll, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.h;
            if (!actionBarOverlayLayout2.y0) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.z = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(nwb.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.i;
            WeakHashMap weakHashMap = eaf.a;
            t9f.s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void i0(boolean z) {
        if (z) {
            this.i.setTabContainer(null);
            ((cme) this.j).getClass();
        } else {
            ((cme) this.j).getClass();
            this.i.setTabContainer(null);
        }
        cme cmeVar = (cme) this.j;
        cmeVar.getClass();
        cmeVar.a.setCollapsible(false);
        this.h.setHasNonEmbeddedTabs(false);
    }

    @Override // defpackage.n1g
    public final void j(boolean z) {
        if (z == this.q) {
            return;
        }
        this.q = z;
        ArrayList arrayList = this.r;
        if (arrayList.size() <= 0) {
            return;
        }
        hr1.r(arrayList.get(0));
        throw null;
    }

    public final void j0(boolean z) {
        boolean z2 = this.v || !this.u;
        View view = this.l;
        mv4 mv4Var = this.C;
        if (!z2) {
            if (this.w) {
                this.w = false;
                acf acfVar = this.x;
                if (acfVar != null) {
                    acfVar.a();
                }
                int i = this.s;
                rrf rrfVar = this.A;
                if (i != 0 || (!this.y && !z)) {
                    rrfVar.c();
                    return;
                }
                this.i.setAlpha(1.0f);
                this.i.setTransitioning(true);
                acf acfVar2 = new acf();
                float f = -this.i.getHeight();
                if (z) {
                    this.i.getLocationInWindow(new int[]{0, 0});
                    f -= r12[1];
                }
                zbf zbfVarA = eaf.a(this.i);
                zbfVarA.e(f);
                View view2 = (View) zbfVarA.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(mv4Var != null ? new c00(mv4Var, view2) : null);
                }
                boolean z3 = acfVar2.e;
                ArrayList arrayList = acfVar2.a;
                if (!z3) {
                    arrayList.add(zbfVarA);
                }
                if (this.t && view != null) {
                    zbf zbfVarA2 = eaf.a(view);
                    zbfVarA2.e(f);
                    if (!acfVar2.e) {
                        arrayList.add(zbfVarA2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = D;
                boolean z4 = acfVar2.e;
                if (!z4) {
                    acfVar2.c = accelerateInterpolator;
                }
                if (!z4) {
                    acfVar2.b = 250L;
                }
                if (!z4) {
                    acfVar2.d = rrfVar;
                }
                this.x = acfVar2;
                acfVar2.b();
                return;
            }
            return;
        }
        if (this.w) {
            return;
        }
        this.w = true;
        acf acfVar3 = this.x;
        if (acfVar3 != null) {
            acfVar3.a();
        }
        this.i.setVisibility(0);
        int i2 = this.s;
        rrf rrfVar2 = this.B;
        if (i2 == 0 && (this.y || z)) {
            this.i.setTranslationY(0.0f);
            float f2 = -this.i.getHeight();
            if (z) {
                this.i.getLocationInWindow(new int[]{0, 0});
                f2 -= r12[1];
            }
            this.i.setTranslationY(f2);
            acf acfVar4 = new acf();
            zbf zbfVarA3 = eaf.a(this.i);
            zbfVarA3.e(0.0f);
            View view3 = (View) zbfVarA3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(mv4Var != null ? new c00(mv4Var, view3) : null);
            }
            boolean z5 = acfVar4.e;
            ArrayList arrayList2 = acfVar4.a;
            if (!z5) {
                arrayList2.add(zbfVarA3);
            }
            if (this.t && view != null) {
                view.setTranslationY(f2);
                zbf zbfVarA4 = eaf.a(view);
                zbfVarA4.e(0.0f);
                if (!acfVar4.e) {
                    arrayList2.add(zbfVarA4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = E;
            boolean z6 = acfVar4.e;
            if (!z6) {
                acfVar4.c = decelerateInterpolator;
            }
            if (!z6) {
                acfVar4.b = 250L;
            }
            if (!z6) {
                acfVar4.d = rrfVar2;
            }
            this.x = acfVar4;
            acfVar4.b();
        } else {
            this.i.setAlpha(1.0f);
            this.i.setTranslationY(0.0f);
            if (this.t && view != null) {
                view.setTranslationY(0.0f);
            }
            rrfVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.h;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = eaf.a;
            r9f.c(actionBarOverlayLayout);
        }
    }

    @Override // defpackage.n1g
    public final int q() {
        return ((cme) this.j).b;
    }

    @Override // defpackage.n1g
    public final Context w() {
        if (this.g == null) {
            TypedValue typedValue = new TypedValue();
            this.f.getTheme().resolveAttribute(ylb.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.g = new ContextThemeWrapper(this.f, i);
            } else {
                this.g = this.f;
            }
        }
        return this.g;
    }

    public trf(Dialog dialog) {
        super(3);
        new ArrayList();
        this.r = new ArrayList();
        this.s = 0;
        this.t = true;
        this.w = true;
        this.A = new rrf(this, 0);
        this.B = new rrf(this, 1);
        this.C = new mv4(29, this);
        h0(dialog.getWindow().getDecorView());
    }
}
